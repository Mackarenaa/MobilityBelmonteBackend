package com.mobilitybelmonte.model

enum class Rol {PASAJERO, CONDUCTOR, ADMIN}

enum class EstadoViaje {
    PENDIENTE, ASIGNADO, EN_CURSO, FINALIZADO;

    /* El flujo solo podra avanzar de 1 en 1 */
    fun puedeAvanzarA(siguiente: EstadoViaje): Boolean = siguiente.ordinal == ordinal + 1
}
