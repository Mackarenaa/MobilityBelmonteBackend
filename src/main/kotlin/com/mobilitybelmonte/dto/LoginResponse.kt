package com.mobilitybelmonte.dto

import com.mobilitybelmonte.model.Rol

class LoginResponse (
    val usuarioId: Long?,
    val nombre: String,
    val rol: Rol,
    val perfilId: Long?)