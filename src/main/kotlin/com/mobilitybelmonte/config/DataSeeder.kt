package com.mobilitybelmonte.config

import com.mobilitybelmonte.model.Pasajero
import com.mobilitybelmonte.model.Rol
import com.mobilitybelmonte.model.Usuario
import com.mobilitybelmonte.model.Conductor
import com.mobilitybelmonte.model.EstadoViaje
import com.mobilitybelmonte.model.HistorialEstado
import com.mobilitybelmonte.model.Viaje
import com.mobilitybelmonte.repository.ConductorRepository
import com.mobilitybelmonte.repository.HistorialEstadoRepository
import com.mobilitybelmonte.repository.PasajeroRepository
import com.mobilitybelmonte.repository.UsuarioRepository
import com.mobilitybelmonte.repository.ViajeRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.password.PasswordEncoder
import java.time.LocalDate
import java.time.LocalTime


@Configuration
class DataSeeder {

    @Bean
    fun seed (
        usuarios: UsuarioRepository,
        pasajeros: PasajeroRepository,
        conductores: ConductorRepository,
        viajes: ViajeRepository,
        historial: HistorialEstadoRepository,
        encoder: PasswordEncoder
    ): CommandLineRunner = CommandLineRunner {
        if (usuarios.count() > 0) return@CommandLineRunner
        val hash = encoder.encode("Demo1234") ?: error("No se puede codificar la clave")

        usuarios.save(Usuario("Admin Demo", "admin@belmonte.test", hash, Rol.ADMIN))

        val p1 = pasajeros.save(Pasajero(usuarios.save(Usuario("Pasajero Uno", "pasajero1@belmonte.test", hash, Rol.PASAJERO)), "Empresa Demo A"))
        val p2 = pasajeros.save(Pasajero(usuarios.save(Usuario("Pasajero Dos", "pasajero2@belmonte.test", hash, Rol.PASAJERO)), "Empresa Demo B"))

        val c1 = conductores.save(Conductor(usuarios.save(Usuario("Conductor Uno", "conductor1@belmonte.test", hash, Rol.CONDUCTOR)), "AAAA-11"))
        conductores.save(Conductor(usuarios.save(Usuario("Conductor Dos", "conductor2@belmonte.test", hash, Rol.CONDUCTOR)), "AAAA-11"))

        fun crearViaje(
            p: Pasajero, c: Conductor?, estado: EstadoViaje, hora: LocalTime,
            oDir: String, oLat: Double, oLng: Double, dDir: String,
            dLat: Double, dLng: Double, vuelo: String?
        ){
            val v = viajes.save(
                Viaje(
                    pasajero = p, fecha = LocalDate.now(), hora = hora,
                    origenDireccion = oDir, origenLat = oLat, origenLng = oLng,
                    destinoDireccion = dDir, destinoLat = dLat, destinoLng = dLng,
                    numeroVuelo = vuelo, conductor = c, estado = estado
                )
            )
            historial.save(HistorialEstado(v, estado))
        }

        crearViaje(p1, c1, EstadoViaje.ASIGNADO, LocalTime.of(8, 30),
            "Aeropuerto SCL", 33.3930, -70.7858, "Las Condes, Av Apoquindo", -33.4089, 70.5670, "LA502")
        crearViaje(p2, null, EstadoViaje.PENDIENTE, LocalTime.of(11, 0),
            "Providencia, Av. Providencia", -33.4263, -70.6110, "Vitacura, Av Vitacura", -33.3900, -70.5760, null)
        crearViaje(p1, c1, EstadoViaje.EN_CURSO, LocalTime.of(16, 15),
            "Santiago Centro", -33.4372, -79.6506, "Aeropuerto SCL", -33.3930, -70.7858, "La801")
    }
}