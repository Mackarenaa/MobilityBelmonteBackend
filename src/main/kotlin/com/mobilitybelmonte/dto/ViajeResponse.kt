package com.mobilitybelmonte.dto

import com.mobilitybelmonte.model.EstadoViaje
import com.mobilitybelmonte.model.Viaje
import java.time.LocalDate
import java.time.LocalTime

const val PREFIJO_QR = "BELMONTE-V"
data class ViajeResponse (
    val id: Long?,
    val pasajeroId: Long?,
    val pasajeroNombre: String,
    val conductorId: Long?,
    val conductorNombre: String?,
    val fecha: LocalDate,
    val hora: LocalTime,
    val origenDireccion: String,
    val origenLat: Double,
    val origenLng: Double,
    val destinoDireccion: String,
    val destinoLat: Double,
    val destinoLng: Double,
    val numeroVuelo: String?,
    val estado: EstadoViaje,
    val codigoQr: String
){
    companion object {
        fun from(v: Viaje) = ViajeResponse(
            id = v.id,
            pasajeroId = v.pasajero.id,
            pasajeroNombre = v.pasajero.usuario.nombre,
            conductorId = v.conductor?.id,
            conductorNombre = v.conductor?.usuario?.nombre,
            fecha = v.fecha,
            hora = v.hora,
            origenDireccion = v.origenDireccion,
            origenLat = v.origenLat,
            origenLng = v.origenLng,
            destinoDireccion = v.destinoDireccion,
            destinoLat = v.destinoLat,
            destinoLng = v.destinoLng,
            numeroVuelo = v.numeroVuelo,
            estado = v.estado,
            codigoQr = "$PREFIJO_QR${v.id}"
        )
  }
}