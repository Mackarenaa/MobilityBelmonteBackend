package com.mobilitybelmonte.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

class AbordajeResquest (
    @field:NotBlank val codigoQr: String?,
    @field:NotNull val conductorId: Long?
)