package com.mobilitybelmonte.repository

import com.mobilitybelmonte.model.Conductor
import org.springframework.data.jpa.repository.JpaRepository

interface ConductorRepository : JpaRepository<Conductor, Long> {
    fun findByUsuarioId (usuarioId: Long): Conductor?
    fun findByDisponibilidadTrue(): List<Conductor>
}