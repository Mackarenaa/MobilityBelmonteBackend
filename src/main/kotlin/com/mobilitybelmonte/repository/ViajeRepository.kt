package com.mobilitybelmonte.repository

import com.mobilitybelmonte.model.EstadoViaje
import com.mobilitybelmonte.model.Viaje
import org.springframework.data.jpa.repository.JpaRepository
import java.time.LocalDate

interface ViajeRepository : JpaRepository<Viaje, Long> {
    fun findByPasajeroIdOrderByFechaDescHoraDesc (pasajeroId: Long): List<Viaje>
    fun findByEstadoOrderByFechaAscHoraAsc (estado: EstadoViaje): List<Viaje>
    fun findByConductorIdAndFechaOrderByHoraAsc (conductorId: Long, fecha: LocalDate): List<Viaje>
    fun findByConductorIdOrderByFechaAscHoraAsc (conductorId: Long): List<Viaje>
}