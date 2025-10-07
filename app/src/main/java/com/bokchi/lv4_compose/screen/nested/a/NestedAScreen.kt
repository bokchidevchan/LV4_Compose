package com.bokchi.lv4_compose.screen.nested

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object NestedAScreen : Screen, Parcelable {
    data class State(
        val onGoNext: () -> Unit,
        val onResetRoot: () -> Unit
    ) : CircuitUiState
}

