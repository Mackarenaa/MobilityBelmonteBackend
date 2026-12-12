package com.mobilitybelmonte.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table (name = "historial_estado")
class HistorialEstado (
    @ManyToOne(optional = false)
    @JoinColumn(name = "viaje_id")
    var viaje: Viaje,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var estado: EstadoViaje,

    var fechaCambio: LocalDateTime = LocalDateTime.now(),

    @Id @GeneratedValue (strategy = GenerationType.IDENTITY)
    var id: Long? = null
    )