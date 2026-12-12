package com.mobilitybelmonte.controller

import com.mobilitybelmonte.dto.AbordajeResquest
import com.mobilitybelmonte.dto.AsignarRequest
import com.mobilitybelmonte.dto.EstadoRequest
import com.mobilitybelmonte.dto.HistorialResponse
import com.mobilitybelmonte.dto.ViajeRequest
import com.mobilitybelmonte.dto.ViajeResponse
import com.mobilitybelmonte.service.ViajeService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/viajes")
class ViajeController (private val service: ViajeService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun crear (@Valid @RequestBody req: ViajeRequest) : ViajeResponse = service.crear(req)

    @GetMapping("/{id}")
    fun obtener(@PathVariable id: Long): ViajeResponse = service.obtener(id)

    @GetMapping("/pasajero/{pasajeroId}")
    fun porPasajero (@PathVariable pasajeroId: Long) : List<ViajeResponse> = service.porPasajero(pasajeroId)

    @GetMapping("/pendientes")
    fun pendientes(): List<ViajeResponse> = service.pendientes()

    @GetMapping("/historial")
    fun historial(@RequestParam ids: List<Long>): List<HistorialResponse> = service.historialDe(ids)

    @PutMapping("/{id}/asignar")
    fun asignar (@PathVariable id: Long, @Valid @RequestBody req: AsignarRequest) : ViajeResponse =
        service.asignar(id, req.conductorId!!)

    @PatchMapping("/{id}/estado")
    fun cambiarEstado (@PathVariable id: Long, @Valid @RequestBody req: EstadoRequest) : ViajeResponse =
        service.cambiarEstado(id, req.estado!!)


    @PostMapping("/abordaje")
    fun abordaje(@Valid @RequestBody req: AbordajeResquest): ViajeResponse = service.confirmarAbordaje(req)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun cancelar(@PathVariable id: Long) = service.cancelar(id)
}
