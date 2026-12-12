package com.mobilitybelmonte.service

import com.mobilitybelmonte.exceptions.CredencialesInvalidasException
import com.mobilitybelmonte.dto.LoginRequest
import com.mobilitybelmonte.dto.LoginResponse
import com.mobilitybelmonte.model.Rol
import com.mobilitybelmonte.repository.ConductorRepository
import com.mobilitybelmonte.repository.PasajeroRepository
import com.mobilitybelmonte.repository.UsuarioRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service



@Service
class AuthService (
    private val usuarios: UsuarioRepository,
    private val pasajeros: PasajeroRepository,
    private val conductores: ConductorRepository,
    private val encoder: PasswordEncoder
){
    fun login(req: LoginRequest) : LoginResponse{
        val u = usuarios.findByCorreo(req.correo!!)
            ?.takeIf { encoder.matches(req.password!!, it.contrasenaHash) }
            ?: throw CredencialesInvalidasException()

        val perfilId = when (u.rol) {
            Rol.PASAJERO -> pasajeros.findByUsuarioId(u.id!!)?.id
            Rol.CONDUCTOR -> conductores.findByUsuarioId(u.id!!)?.id
            Rol.ADMIN -> null
        }
        return LoginResponse(u.id, u.nombre, u.rol, perfilId)
    }
}