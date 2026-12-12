package com.mobilitybelmonte.repository

import org.springframework.data.jpa.repository.JpaRepository
import com.mobilitybelmonte.model.Usuario


interface UsuarioRepository : JpaRepository<Usuario, Long> {
    fun findByCorreo (correo: String): Usuario?
}