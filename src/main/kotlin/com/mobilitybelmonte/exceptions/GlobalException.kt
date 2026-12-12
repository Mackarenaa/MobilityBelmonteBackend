package com.mobilitybelmonte.exceptions

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.http.converter.HttpMessageNotReadableException


@RestControllerAdvice
class GlobalException {

    @ExceptionHandler(RecursoNoEncontradoException::class)
    fun noEncontrado(ex: RecursoNoEncontradoException) = build(HttpStatus.NOT_FOUND, ex.message)

    @ExceptionHandler(ReglaNegocioException::class)
    fun reglaNegocio(ex: ReglaNegocioException) = build(HttpStatus.CONFLICT, ex.message)

    @ExceptionHandler(CredencialesInvalidasException::class)
    fun credenciales(ex: CredencialesInvalidasException) = build(HttpStatus.UNAUTHORIZED, ex.message)

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun validacion(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val detalles = ex.bindingResult.fieldErrors.associate { it.field to (it.defaultMessage ?: "Valor inválido") }
        return build(HttpStatus.BAD_GATEWAY, "Datos Inválidos", detalles)
    }

    @ExceptionHandler(HttpMessageNotReadableException::class, MethodArgumentTypeMismatchException::class)
    fun formato(ex: Exception) =
        build(HttpStatus.BAD_REQUEST, "Formato de datos inválido (revise fechas, horas y estados).")
    private fun build(status:HttpStatus, mensaje: String?, detalles: Map<String, String>? = null) =
        ResponseEntity.status(status).body(ErrorResponse(status.value(), mensaje ?: status.reasonPhrase, detalles))
}
