package com.bokchi.lv4_compose.screen.sampleScreen

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class AddFavoritesPresenter(
    private val screen: AddFavoritesScreen,
    private val navigator: Navigator
) : Presenter<AddFavoritesScreen.State> {

    @Composable
    override fun present(): AddFavoritesScreen.State {
        val idText = "생성된 UUID: ${screen.externalId}"
        return AddFavoritesScreen.State(
            idText = idText,
            eventSink = { event ->
                when (event) {
                    AddFavoritesScreen.Event.BackClicked -> navigator.pop()
                }
            }
        )
    }

    class Factory : Presenter.Factory {
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? =
            if (screen is AddFavoritesScreen)
                AddFavoritesPresenter(screen, navigator)
            else null
    }
}
