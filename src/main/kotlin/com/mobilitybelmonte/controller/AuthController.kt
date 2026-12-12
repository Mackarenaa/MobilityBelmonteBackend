package com.mobilitybelmonte.controller

import com.mobilitybelmonte.dto.LoginRequest
import com.mobilitybelmonte.dto.LoginResponse
import com.mobilitybelmonte.service.AuthService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/auth")
class AuthController (
    private val auth: AuthService
){
    @PostMapping("/login")
    fun login(@Valid @RequestBody req: LoginRequest) : LoginResponse = auth.login(req)
}