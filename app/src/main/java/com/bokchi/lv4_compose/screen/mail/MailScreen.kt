package com.bokchi.lv4_compose.screen.mail

import android.os.Parcelable
import com.bokchi.lv4_compose.model.Email
import com.slack.circuit.runtime.CircuitUiEvent
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object MailScreen : Screen, Parcelable {
    data class State(
        val emails: List<Email> = emptyList(),
        val isLoading: Boolean = true,
        val eventSink: (Event) -> Unit
    ) : CircuitUiState

    sealed class Event : CircuitUiEvent {
        data class EmailClicked(val email: Email) : Event()
        data class DeleteRequest(val email: Email) : Event()
        object Reload : Event()
    }
}
