package com.ninjageeksco.wiseapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ninjageeksco.wiseapp.data.AdviceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AdviceViewModel(private val repository: AdviceRepository = AdviceRepository()) : ViewModel() {

    private val _uiState = MutableStateFlow<AdviceState>(AdviceState.Loading)
    val uiState: StateFlow<AdviceState> = _uiState.asStateFlow()

    init {
        fetchAdvice()
    }

    fun fetchAdvice() {
        viewModelScope.launch {
            _uiState.value = AdviceState.Loading
            try {
                val response = repository.getAdvice()
                _uiState.value = AdviceState.Success(response.slip.advice)
            } catch (e: Exception) {
                _uiState.value = AdviceState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}
