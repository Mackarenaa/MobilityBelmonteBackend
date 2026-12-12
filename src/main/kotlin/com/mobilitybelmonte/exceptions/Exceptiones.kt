package com.mobilitybelmonte.exceptions

class RecursoNoEncontradoException (mensaje: String) : RuntimeException(mensaje)

class ReglaNegocioException (mensaje: String) : RuntimeException(mensaje)

class CredencialesInvalidasException : RuntimeException("Correo o contraseña incorrecto")

data class ErrorResponse(val status: Int, val mensaje: String, val detalles: Map<String, String>? = null)
