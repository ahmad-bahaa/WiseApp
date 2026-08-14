package com.ninjageeksco.wiseapp.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET

interface AdviceApiService {
    @GET("advice")
    suspend fun getAdvice(): AdviceResponse
}

object RetrofitClient {
    private const val BASE_URL = "https://api.adviceslip.com/"
    
    private val json = Json { ignoreUnknownKeys = true }
    
    val service: AdviceApiService by lazy {
        val contentType = "application/json".toMediaType()
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(AdviceApiService::class.java)
    }
}
