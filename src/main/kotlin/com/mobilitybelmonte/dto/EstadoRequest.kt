package com.mobilitybelmonte.dto

import com.mobilitybelmonte.model.EstadoViaje
import jakarta.validation.constraints.NotNull

data class EstadoRequest (
    @field:NotNull val estado: EstadoViaje?
)