package com.ninjageeksco.wiseapp.data

import kotlinx.serialization.Serializable

@Serializable
data class AdviceResponse(
    val slip: AdviceSlip
)

@Serializable
data class AdviceSlip(
    val id: Int,
    val advice: String
)
