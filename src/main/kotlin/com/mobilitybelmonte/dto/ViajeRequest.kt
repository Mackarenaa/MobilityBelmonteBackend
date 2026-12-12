package com.mobilitybelmonte.dto

import jakarta.validation.constraints.FutureOrPresent
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.time.LocalDate
import java.time.LocalTime

data class ViajeRequest (
    @field:NotNull val pasajeroId: Long?,
    @field:NotNull  @field:FutureOrPresent val fecha: LocalDate?,
    @field:NotNull val hora: LocalTime?,
    @field:NotBlank val origenDireccion: String?,
    @field:NotNull val origenLat: Double?,
    @field:NotNull val origenLng: Double?,
    @field:NotBlank val destinoDireccion: String?,
    @field:NotNull val destinoLat: Double?,
    @field:NotNull val destinoLng: Double?,
    @field:Size (max = 10) val numeroVuelo: String? = null
)