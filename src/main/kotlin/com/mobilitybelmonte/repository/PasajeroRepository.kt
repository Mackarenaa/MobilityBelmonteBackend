package com.mobilitybelmonte.repository

import com.mobilitybelmonte.model.Pasajero
import org.springframework.data.jpa.repository.JpaRepository

interface PasajeroRepository : JpaRepository<Pasajero, Long> {
    fun findByUsuarioId(usuarioId: Long): Pasajero?
}