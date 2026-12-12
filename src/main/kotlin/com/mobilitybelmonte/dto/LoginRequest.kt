package com.mobilitybelmonte.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Email

data class LoginRequest (
    @field:NotBlank @field:Email val correo: String?,
    @field:NotBlank val password: String?
)
