package com.bokchi.lv4_compose.screen.nested

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize
import com.slack.circuit.foundation.NavEvent

enum class InitialChild { A, B }

@Parcelize
data class ParentScreen(val initial: InitialChild) : Screen, Parcelable {
    data class State(
        val child: Screen,
        val photoUri: String?,
        val onTakePhotoClick: () -> Unit,
        val eventSink: (Event) -> Unit
    ) : CircuitUiState

    sealed class Event : CircuitUiEvent {
        data class NestedNav(val navEvent: NavEvent) : Event()
    }
}
