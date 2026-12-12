package com.mobilitybelmonte.model

import  jakarta.persistence.*

@Entity
@Table(name = "pasajero")
class Pasajero (
    @OneToOne(optional = false)
    @JoinColumn (name =  "usuario_id", unique = true)
    var usuario: Usuario,

    @Column(length = 100)
    var empresa: String? = null,

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    var id: Long? = null
)