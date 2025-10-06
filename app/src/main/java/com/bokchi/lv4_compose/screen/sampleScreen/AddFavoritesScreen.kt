package com.bokchi.lv4_compose.screen.sampleScreen

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class AddFavoritesScreen(val externalId: UUID) : Screen, Parcelable {
    data class State(
        val isLoading: Boolean,
        val data: String?,
        val eventSink: (Event) -> Unit
    ) : CircuitUiState

    sealed class Event : CircuitUiEvent {
        data object BackClicked : Event()
    }
}
