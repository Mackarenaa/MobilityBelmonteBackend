package com.mobilitybelmonte.dto

import jakarta.validation.constraints.NotNull

data class AsignarRequest (
    @field:NotNull val conductorId: Long?
)