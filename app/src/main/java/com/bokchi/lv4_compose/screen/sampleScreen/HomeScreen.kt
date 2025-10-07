package com.bokchi.lv4_compose.screen.sampleScreen

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
data object HomeScreen : Screen, Parcelable {
    data class State(
        val eventSink: (Event) -> Unit
    ) : CircuitUiState

    sealed class Event : CircuitUiEvent {
        data object AddFavoriteClicked : Event()
        data object NestedExampleClicked : Event() // nested 예제 진입 이벤트 추가
    }
}
