package com.bokchi.lv4_compose.screen.search

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object SearchScreen : Screen, Parcelable

data class SearchState(val dummy: String = "") : CircuitUiState
