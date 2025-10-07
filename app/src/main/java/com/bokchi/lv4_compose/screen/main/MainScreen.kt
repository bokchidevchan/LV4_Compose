package com.bokchi.lv4_compose.screen.main

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object MainScreen : Screen, Parcelable {
    data class State(
        val selectedTab: MainTab = MainTab.Home,
        val eventSink: (Event) -> Unit
    ) : CircuitUiState

    sealed class Event : CircuitUiEvent {
        data class TabSelected(val tab: MainTab) : Event()
    }
}

enum class MainTab { Home, Search, Mail, Setting }

