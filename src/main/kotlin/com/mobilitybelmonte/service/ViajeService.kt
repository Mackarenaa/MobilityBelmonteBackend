package com.mobilitybelmonte.service

import com.mobilitybelmonte.dto.AbordajeResquest
import com.mobilitybelmonte.dto.HistorialResponse
import com.mobilitybelmonte.dto.PREFIJO_QR
import com.mobilitybelmonte.exceptions.RecursoNoEncontradoException
import com.mobilitybelmonte.exceptions.ReglaNegocioException
import com.mobilitybelmonte.dto.ViajeRequest
import com.mobilitybelmonte.dto.ViajeResponse
import com.mobilitybelmonte.model.EstadoViaje
import com.mobilitybelmonte.model.HistorialEstado
import com.mobilitybelmonte.model.Viaje
import com.mobilitybelmonte.repository.ConductorRepository
import com.mobilitybelmonte.repository.HistorialEstadoRepository
import com.mobilitybelmonte.repository.PasajeroRepository
import com.mobilitybelmonte.repository.ViajeRepository
import org.springframework.transaction.annotation.Transactional
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.time.LocalDate


@Service
@Transactional
class ViajeService (
    private val viajes: ViajeRepository,
    private val pasajeros: PasajeroRepository,
    private val conductores: ConductorRepository,
    private val historial: HistorialEstadoRepository
){
    fun crear(r: ViajeRequest): ViajeResponse {
        val pasajero = pasajeros.findByIdOrNull(r.pasajeroId ?: throw RecursoNoEncontradoException("El ID del pasajero es obligatorio"))
            ?: throw RecursoNoEncontradoException("Pasajero no encontrado")

        val viaje = viajes.save(
            Viaje(
                pasajero = pasajero,
                fecha = r.fecha ?: throw RecursoNoEncontradoException("La fecha es Obligatoria"),
                hora = r.hora ?: throw RecursoNoEncontradoException("La hora"),
                origenDireccion = r.origenDireccion ?: throw RecursoNoEncontradoException("La Dirección de origen es obligatoria"),
                origenLat =  r.origenLat ?: throw RecursoNoEncontradoException("La latitud es origen es obligatoria"),
                origenLng = r.origenLng ?: throw RecursoNoEncontradoException("La longitud es origen es obligatoria"),
                destinoDireccion = r.destinoDireccion ?: throw RecursoNoEncontradoException("La direccion de destino es obligatoria"),
                destinoLat = r.destinoLat ?: throw RecursoNoEncontradoException("La latitud de destino es obligatoria"),
                destinoLng = r.destinoLng ?: throw RecursoNoEncontradoException("La longitud de destino es obligatoria"),
                numeroVuelo = r.numeroVuelo,
            )
        )
        registrar(viaje)
        return ViajeResponse.from(viaje)
    }

    @Transactional(readOnly = true)
    fun obtener (id: Long) : ViajeResponse = ViajeResponse.from(buscar(id))

    @Transactional(readOnly = true)
    fun porPasajero (pasajeroId: Long) : List<ViajeResponse> =
        viajes.findByPasajeroIdOrderByFechaDescHoraDesc(pasajeroId).map(ViajeResponse::from)

    @Transactional(readOnly = true)
    fun pendientes() : List<ViajeResponse> =
        viajes.findByEstadoOrderByFechaAscHoraAsc(EstadoViaje.PENDIENTE).map (ViajeResponse::from)

    @Transactional(readOnly = true)
    fun porConductor (conductordId: Long, fecha: LocalDate?) : List<ViajeResponse> {
        if (!conductores.existsById(conductordId)) throw RecursoNoEncontradoException("Conductor no encontrado")
        val lista = if (fecha != null) {
            viajes.findByConductorIdAndFechaOrderByHoraAsc(conductordId, fecha)
        } else {
            viajes.findByConductorIdOrderByFechaAscHoraAsc(conductordId)
        }
        return lista.map(ViajeResponse::from)
    }

    @Transactional(readOnly = true)
    fun historialDe(ids: List<Long>): List<HistorialResponse> =
        historial.findByViajeIdInOrderById(ids).map(HistorialResponse::from)

    fun asignar (viajeId: Long, conductorId: Long) : ViajeResponse {
        val viaje = buscar(viajeId)
        if (viaje.estado != EstadoViaje.PENDIENTE){
            throw ReglaNegocioException ("Solo se puedo asignar un viaje con estado PENDIENTE")
        }
        val conductor = conductores.findByIdOrNull(conductorId)
            ?: throw RecursoNoEncontradoException ("Conductor no encontrado")
        if (!conductor.disponibilidad) throw ReglaNegocioException ("Conductor no disponible")

        viaje.conductor = conductor
        viaje.estado = EstadoViaje.ASIGNADO
        val guardado = viajes.save(viaje)
        registrar (guardado)
        return ViajeResponse.from(guardado)
    }

    fun cambiarEstado (viajeId: Long, nuevo: EstadoViaje) : ViajeResponse {
        val viaje = buscar(viajeId)
        if (nuevo == EstadoViaje.PENDIENTE || nuevo == EstadoViaje.ASIGNADO) {
            throw ReglaNegocioException ("Para asignar un viaje utiliza en endpoint de asignación")
        }
        if (nuevo.ordinal != viaje.estado.ordinal + 1) {
            throw ReglaNegocioException("Transición no permitida: ${viaje.estado} -> $nuevo")
        }
        viaje.estado = nuevo
        val guardado = viajes.save(viaje)
        registrar(guardado)
        return ViajeResponse.from(guardado)
    }

    fun cancelar(viajeId: Long) {
        val viaje = buscar(viajeId)
        if (viaje.estado != EstadoViaje.PENDIENTE) {
            throw ReglaNegocioException("Solo se puede cancelar un viaje en estado PENDIENTE")
        }
        historial.deleteByViajeId(viajeId)
        viajes.delete(viaje)
    }
    fun confirmarAbordaje(req: AbordajeResquest): ViajeResponse {
        val texto = req.codigoQr!!.trim()
        if (!texto.startsWith(PREFIJO_QR)) throw RecursoNoEncontradoException("Código QR no reconocido")
        val id = texto.removePrefix(PREFIJO_QR).toLongOrNull()
            ?: throw RecursoNoEncontradoException("Código QR no reconocido")

        val viaje = viajes.findByIdOrNull(id)
            ?: throw RecursoNoEncontradoException("Código QR no reconocido")
        if (viaje.conductor?.id != req.conductorId) {
            throw ReglaNegocioException("Este viaje está asignado a otro conductor")
        }
        if (viaje.estado != EstadoViaje.ASIGNADO) {
            throw ReglaNegocioException("El viaje no está listo para iniciar (estado: ${viaje.estado})")
        }
        viaje.estado = EstadoViaje.EN_CURSO
        val guardado = viajes.save(viaje)
        registrar(guardado)
        return ViajeResponse.from(guardado)
    }

    private fun buscar (id: Long) : Viaje =
        viajes.findByIdOrNull(id) ?: throw RecursoNoEncontradoException ("Viaje no encontrado")

    private fun registrar (viaje: Viaje) {
        historial.save(HistorialEstado(viaje, viaje.estado))
    }


}