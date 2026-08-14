package com.ninjageeksco.wiseapp.ui

sealed interface AdviceState {
    object Loading : AdviceState
    data class Success(val advice: String) : AdviceState
    data class Error(val message: String) : AdviceState
}
