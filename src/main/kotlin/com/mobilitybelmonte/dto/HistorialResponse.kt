package com.mobilitybelmonte.dto

import com.mobilitybelmonte.model.EstadoViaje
import com.mobilitybelmonte.model.HistorialEstado
import java.time.LocalDateTime

class HistorialResponse (
    val viajeId: Long?,
    val estado: EstadoViaje,
    val fechaCambio: LocalDateTime
) {
    companion object {
        fun from(h: HistorialEstado) = HistorialResponse(h.viaje.id, h.estado, h.fechaCambio)
    }
}