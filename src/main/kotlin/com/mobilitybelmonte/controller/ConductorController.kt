package com.mobilitybelmonte.controller

import com.mobilitybelmonte.dto.ConductorResponse
import com.mobilitybelmonte.dto.ViajeResponse
import com.mobilitybelmonte.service.ConductorService
import com.mobilitybelmonte.service.ViajeService
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDate

@RestController
@RequestMapping("/api/conductores")
class ConductorController (
    private val conductorService: ConductorService,
    private val viajeService: ViajeService
){
    @GetMapping("disponibles")
    fun disponibles() : List<ConductorResponse> = conductorService.dispinibles()

    @GetMapping("/{id}/viajes")
    fun viajes(
        @PathVariable id: Long,
        @RequestParam(required = false) @DateTimeFormat (iso = DateTimeFormat.ISO.DATE) fecha: LocalDate?
    ): List<ViajeResponse> = viajeService.porConductor(id, fecha)
}