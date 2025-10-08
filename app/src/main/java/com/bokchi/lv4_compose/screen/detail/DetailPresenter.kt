package com.bokchi.lv4_compose.screen.detail

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class DetailPresenter(
    private val screen: DetailScreen,
    private val navigator: Navigator
) : Presenter<DetailUiState> {

    @Composable
    override fun present(): DetailUiState =
        DetailUiState(screen.title, screen.content) {
            navigator.pop()
        }

    class Factory : Presenter.Factory {
        override fun create(screen: Screen, navigator: Navigator, context: CircuitContext): Presenter<*>? =
            if (screen is DetailScreen) DetailPresenter(screen, navigator) else null
    }
}

data class DetailUiState(
    val title: String,
    val content: String,
    val onBackClick: () -> Unit
) : CircuitUiState
