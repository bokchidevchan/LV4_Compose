package com.bokchi.lv4_compose.screen.sampleScreen

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import java.util.UUID
import com.bokchi.lv4_compose.screen.nested.ParentScreen
import com.bokchi.lv4_compose.screen.nested.InitialChild

class HomePresenter(
    private val navigator: Navigator
) : Presenter<HomeScreen.State> {

    @Composable
    override fun present(): HomeScreen.State {
        val eventSink: (HomeScreen.Event) -> Unit = { event ->
            when (event) {
                HomeScreen.Event.AddFavoriteClicked ->
                    navigator.goTo(AddFavoritesScreen(UUID.randomUUID()))
                HomeScreen.Event.NestedExampleClicked ->
                    navigator.goTo(ParentScreen(InitialChild.A))
            }
        }
        return HomeScreen.State(eventSink)
    }

    class Factory : Presenter.Factory {
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? =
            if (screen is HomeScreen) HomePresenter(navigator) else null
    }
}
