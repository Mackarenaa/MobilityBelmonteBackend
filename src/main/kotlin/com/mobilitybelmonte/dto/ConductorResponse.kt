package com.mobilitybelmonte.dto

import com.mobilitybelmonte.model.Conductor

data class ConductorResponse (
    val id: Long?,
    val nombre: String,
    val patenteVehiculo: String?,
    val disponible: Boolean) {
    companion object {
        fun from(c: Conductor) = ConductorResponse(c.id, c.usuario.nombre, c.patenteVehiculo, c.disponibilidad)
    }
}