package com.example.rickandmorty_practice.data

import retrofit2.HttpException
import java.io.IOException

suspend fun <T> safeApiCall(call: suspend () -> T): Result <T> {
    return try {
        Result.success(call())
    } catch (e: HttpException) {
        // En Retrofit, todos los errores 3xx, 4xx y 5xx caen dentro de HttpException
        val code = e.code()
        val message = when (code) {
            in 300..399 -> "Redirection error: $code"
            in 400..499 -> "Client error: $code"
            in 500..599 -> "Server error: $code"
            else -> "HTTP error: $code"
        }
        Result.failure(Exception(message))
    } catch (e: IOException) {
        // Errores de red (sin internet, timeout, DNS fallido)
        Result.failure(Exception("No internet connection or timeout"))
    } catch (e: Exception) {
        // Cualquier otro error inesperado (ej. error al parsear el JSON)
        Result.failure(e)
    }
}