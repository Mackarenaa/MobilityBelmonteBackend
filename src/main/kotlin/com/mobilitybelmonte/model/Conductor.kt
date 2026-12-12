package com.mobilitybelmonte.model

import jakarta.persistence.*

@Entity
@Table(name = "conductor")
class Conductor (
    @OneToOne(optional = false)
    @JoinColumn(name = "usuario_id", unique = true)
    var usuario: Usuario,

    @Column (name = "patente_vehiculo", length = 10)
    var  patenteVehiculo: String? = null,

    var disponibilidad: Boolean = true,

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    var id: Long? = null
)