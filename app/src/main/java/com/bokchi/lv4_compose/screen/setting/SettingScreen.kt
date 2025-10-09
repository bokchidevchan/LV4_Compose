package com.bokchi.lv4_compose.screen.setting

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object SettingScreen : Screen, Parcelable {
    data class State(
        val isDarkMode: Boolean,
        val eventSink: (Event) -> Unit
    ) : CircuitUiState

    sealed class Event : CircuitUiEvent {
        data class ToggleDarkMode(val enabled: Boolean) : Event()
    }
}
