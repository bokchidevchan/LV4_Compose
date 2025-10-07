package com.bokchi.lv4_compose.screen.nested

import android.os.Parcelable
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.PopResult
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object TakePhotoScreen : Screen, Parcelable {
    @Parcelize
    data class Result(val uri: String) : PopResult

    data class State(
        val onTakePhoto: () -> Unit
    ) : CircuitUiState
}
