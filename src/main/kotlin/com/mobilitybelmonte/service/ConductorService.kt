package com.mobilitybelmonte.service

import com.mobilitybelmonte.dto.ConductorResponse
import com.mobilitybelmonte.repository.ConductorRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


@Service
@Transactional (readOnly = true)
class ConductorService(
    private val conductores: ConductorRepository
){
    fun dispinibles() : List<ConductorResponse> =
        conductores.findByDisponibilidadTrue().map(ConductorResponse::from)
}