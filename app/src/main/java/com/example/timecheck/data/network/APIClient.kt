package com.example.timecheck.data.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.net.HttpURLConnection
import java.net.URL

/**
 * Cliente HTTP de la app.
 * Espejo de Data/Network/APIClient.swift: singleton, misma baseURL, mismo timeout
 * de 30s y las mismas tres operaciones (get, post, postVoid).
 *
 * Las funciones son suspend y corren en Dispatchers.IO, que es el equivalente en
 * Kotlin del async/await sobre URLSession que usa iOS. Cualquier fallo se traduce
 * a [APIError] para que los repositorios no vean excepciones de bajo nivel.
 */
class APIClient private constructor() {

    /** Publico para que los helpers inline puedan resolver el serializador. */
    val json: Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    /**
     * Ejecuta la peticion y devuelve el cuerpo como texto.
     * Es la unica funcion que toca la red; los helpers tipados se apoyan en ella.
     */
    suspend fun requestString(
        endpoint: APIEndpoint,
        method: String,
        body: String? = null
    ): String = withContext(Dispatchers.IO) {
        val url = try {
            URL(BASE_URL + endpoint.path)
        } catch (_: Exception) {
            throw APIError.InvalidURL
        }

        var connection: HttpURLConnection? = null
        try {
            connection = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = method
                connectTimeout = TIMEOUT_MS
                readTimeout = TIMEOUT_MS
                setRequestProperty("Content-Type", "application/json")
                setRequestProperty("Accept", "application/json")
                // TODO: agregar token de autenticacion
                // setRequestProperty("Authorization", "Bearer $token")
                if (body != null) {
                    doOutput = true
                    outputStream.use { stream -> stream.write(body.toByteArray()) }
                }
            }

            val status = connection.responseCode
            if (status !in 200..299) throw APIError.StatusCode(status)

            connection.inputStream.bufferedReader().use { reader -> reader.readText() }
        } catch (e: APIError) {
            throw e
        } catch (e: Exception) {
            throw APIError.Unknown(e)
        } finally {
            connection?.disconnect()
        }
    }

    companion object {
        private const val BASE_URL = "https://api.tubackend.com/v1"
        private const val TIMEOUT_MS = 30_000

        val shared: APIClient by lazy { APIClient() }
    }
}

/** GET tipado. Equivale a `func get<T: Decodable>(_:)` en iOS. */
suspend inline fun <reified T> APIClient.get(endpoint: APIEndpoint): T {
    val raw = requestString(endpoint, method = "GET")
    return try {
        json.decodeFromString<T>(raw)
    } catch (e: Exception) {
        throw APIError.Decoding(e)
    }
}

/** POST tipado con respuesta. Equivale a `func post<Body, T>(_:body:)` en iOS. */
suspend inline fun <reified Body, reified T> APIClient.post(
    endpoint: APIEndpoint,
    body: Body
): T {
    val raw = requestString(endpoint, method = "POST", body = json.encodeToString(body))
    return try {
        json.decodeFromString<T>(raw)
    } catch (e: Exception) {
        throw APIError.Decoding(e)
    }
}

/** POST sin respuesta. Equivale a `func postVoid<Body>(_:body:)` en iOS. */
suspend inline fun <reified Body> APIClient.postVoid(endpoint: APIEndpoint, body: Body) {
    requestString(endpoint, method = "POST", body = json.encodeToString(body))
}
