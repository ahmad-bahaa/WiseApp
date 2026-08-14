package com.ninjageeksco.wiseapp.data

class AdviceRepository(private val apiService: AdviceApiService = RetrofitClient.service) {
    suspend fun getAdvice(): AdviceResponse {
        return apiService.getAdvice()
    }
}
