package com.bokchi.lv4_compose.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CounterViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CounterState())
    val uiState: StateFlow<CounterState> = _uiState

    fun handleIntent(intent: CounterIntent) {
        viewModelScope.launch {
            when (intent) {
                is CounterIntent.Increase ->
                    _uiState.value = _uiState.value.copy(count = _uiState.value.count + 1)
                is CounterIntent.Decrease ->
                    _uiState.value = _uiState.value.copy(count = _uiState.value.count - 1)
            }
        }
    }
}

