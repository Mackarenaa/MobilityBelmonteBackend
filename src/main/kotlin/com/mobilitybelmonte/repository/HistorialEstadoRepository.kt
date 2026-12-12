package com.mobilitybelmonte.repository

import com.mobilitybelmonte.model.HistorialEstado
import org.springframework.data.jpa.repository.JpaRepository

interface HistorialEstadoRepository : JpaRepository<HistorialEstado, Long> {
    fun findByViajeIdInOrderById(ids: List<Long>): List<HistorialEstado>
    fun deleteByViajeId(viajeId: Long)
}