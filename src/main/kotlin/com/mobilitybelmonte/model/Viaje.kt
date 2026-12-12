package com.mobilitybelmonte.model

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

@Entity
@Table(name = "viaje")
class Viaje(
    @ManyToOne(optional = false)
    @JoinColumn(name = "pasajero_id")
    var pasajero: Pasajero,

    var fecha: LocalDate,
    var hora: LocalTime,

    var origenDireccion: String,
    var origenLat: Double,
    var origenLng: Double,

    var destinoDireccion: String,
    var destinoLat: Double,
    var destinoLng: Double,

    @Column(length = 10)
    var numeroVuelo: String? = null,

    /* Esto estara nulo hasta que
    el estado cambie de pendiente */
    @ManyToOne
    @JoinColumn(name = "conductor_id")
    var conductor: Conductor? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var estado: EstadoViaje = EstadoViaje.PENDIENTE,

    var fechaCreacion: LocalDateTime = LocalDateTime.now(),

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
)