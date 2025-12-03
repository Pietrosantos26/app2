package com.example.app_n2.data.remote

import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException
import kotlin.math.pow

class RetryInterceptor(
    private val maxRetries: Int = 3,
    private val baseDelayMs: Long = 1000
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        var response: Response? = null
        var lastException: IOException? = null

        for (attempt in 0..maxRetries) {
            try {
                response = chain.proceed(request)
                
                // Se a resposta foi bem-sucedida ou erro não recuperável, retorna
                if (response.isSuccessful || !shouldRetry(response.code)) {
                    return response
                }
                
                response.close()
            } catch (e: IOException) {
                lastException = e
                if (attempt < maxRetries) {
                    val delay = baseDelayMs * (2.0.pow(attempt.toDouble())).toLong()
                    try {
                        Thread.sleep(delay)
                    } catch (ie: InterruptedException) {
                        Thread.currentThread().interrupt()
                        throw IOException("Interrupted during retry", ie)
                    }
                }
            }
        }

        // Se chegou aqui, todas as tentativas falharam
        throw lastException ?: IOException("Request failed after $maxRetries retries")
    }

    private fun shouldRetry(code: Int): Boolean {
        // Retry em erros 5xx (servidor) e 408 (timeout)
        return code in 500..599 || code == 408
    }
}

