package com.example.timecheck.data.network

/**
 * Errores de la capa de red.
 * Espejo del enum APIError de Data/Network/APIClient.swift.
 */
sealed class APIError(message: String, cause: Throwable? = null) : Exception(message, cause) {
    data object InvalidURL : APIError("URL invalida")
    data object InvalidResponse : APIError("Respuesta invalida del servidor")
    class StatusCode(val code: Int) : APIError("El servidor respondio con codigo $code")
    class Decoding(cause: Throwable) : APIError("No se pudo decodificar la respuesta", cause)
    class Unknown(cause: Throwable) : APIError(cause.message ?: "Error desconocido", cause)
}
