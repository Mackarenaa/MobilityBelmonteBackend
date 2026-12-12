package com.mobilitybelmonte.model

import jakarta.persistence.*

@Entity
@Table(name = "usuario")
class Usuario(
    @Column(nullable = false, length = 100)
    var nombre: String,

    @Column(nullable = false, unique = true, length = 150)
    var correo: String,

    @Column(name = "contrasena_hash", nullable = false)
    var contrasenaHash: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var rol: Rol,

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
)
