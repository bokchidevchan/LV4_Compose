package com.bokchi.lv4_compose.category

import com.slack.circuit.runtime.CircuitUiState

data class CategoryState(
    val selectedCategory: String,
    val onSelectClick: () -> Unit
) : CircuitUiState
