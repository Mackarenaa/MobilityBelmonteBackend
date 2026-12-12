package com.mobilitybelmonte.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class PingController {

    @GetMapping("/ping")
    fun testConnection(): String {
        return "¡El Backend de Belmonte al fin Funciona 😍😁!"
    }
}