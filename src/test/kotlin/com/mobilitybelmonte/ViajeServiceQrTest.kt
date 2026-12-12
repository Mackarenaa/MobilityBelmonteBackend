package com.mobilitybelmonte

import com.mobilitybelmonte.dto.AbordajeResquest
import com.mobilitybelmonte.exceptions.RecursoNoEncontradoException
import com.mobilitybelmonte.exceptions.ReglaNegocioException
import com.mobilitybelmonte.model.Conductor
import com.mobilitybelmonte.model.EstadoViaje
import com.mobilitybelmonte.model.Pasajero
import com.mobilitybelmonte.model.Rol
import com.mobilitybelmonte.model.Usuario
import com.mobilitybelmonte.model.Viaje
import com.mobilitybelmonte.repository.ConductorRepository
import com.mobilitybelmonte.repository.HistorialEstadoRepository
import com.mobilitybelmonte.repository.PasajeroRepository
import com.mobilitybelmonte.repository.ViajeRepository
import com.mobilitybelmonte.service.ViajeService
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import java.time.LocalDate
import java.time.LocalTime
import java.util.Optional
import kotlin.test.Test
import kotlin.test.assertEquals

class ViajeServiceQrTest {
    private val viajes = mockk< ViajeRepository >()
    private val pasajeros = mockk< PasajeroRepository > ()
    private val conductores = mockk<ConductorRepository> ()
    private val historial = mockk <HistorialEstadoRepository> (relaxed = true)
    private val service = ViajeService(viajes, pasajeros, conductores, historial)

    private lateinit var viaje: Viaje
    private lateinit var conductor: Conductor

    @BeforeEach
    fun setup() {
        val pasajero = Pasajero(Usuario("Pasajero Test", "p@test", "x", Rol.PASAJERO), "Demo")
        conductor = Conductor(Usuario("Conductor Test", "c@test", "x", Rol.CONDUCTOR), "ZZZZ-99")
        conductor.id = 7L
        viaje = Viaje (pasajero = pasajero, fecha = LocalDate.now(), hora = LocalTime.of(9, 0),
            origenDireccion = "A", origenLat = 0.0, origenLng = 0.0, destinoDireccion = "B", destinoLat = 1.0, destinoLng = 1.0
        )
        viaje.id = 5L
        every { viajes.findById(5L)} returns Optional.of(viaje)
        every { viajes.save(any<Viaje>()) } answers { firstArg() }
        every { viajes.delete(any<Viaje>()) } just runs
        every { historial.save(any()) } answers { firstArg() }
    }
    @Test
    fun `cancelar uun viaje pendient lo elimina`() {
        service.cancelar(5L)
        verify { viajes.delete(viaje) }
    }

    @Test
    fun `no se puede cancelar un viaje ya asignado`() {
        viaje.estado = EstadoViaje.ASIGNADO
        assertThrows(ReglaNegocioException::class.java) { service.cancelar(5L) }
    }

    @Test
    fun `el QR valido del conductor correcto inicia el viaje`() {
        viaje.estado = EstadoViaje.ASIGNADO
        viaje.conductor = conductor

        val r = service.confirmarAbordaje(AbordajeResquest("BELMONTE-V5", 7))
        assertEquals(EstadoViaje.EN_CURSO, r.estado)
    }

    @Test
    fun `un conductor distinto no puede iniciar el viaje`() {
        viaje.estado = EstadoViaje.ASIGNADO
        viaje.conductor = conductor

        assertThrows(ReglaNegocioException::class.java) {
            service.confirmarAbordaje(AbordajeResquest("BELMONTE-V5", 99L))
        }
    }

    @Test
    fun `un codigo que no es de Belmonte se rechaza`() {
        assertThrows(RecursoNoEncontradoException::class.java) {
            service.confirmarAbordaje(AbordajeResquest("HOLA-123", 7L))
        }
    }
}