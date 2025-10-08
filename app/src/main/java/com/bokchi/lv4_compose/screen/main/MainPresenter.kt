package com.bokchi.lv4_compose.screen.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class MainPresenter(
    private val navigator: Navigator
) : Presenter<MainScreen.State> {

    @Composable
    override fun present(): MainScreen.State {
        var selectedTab by remember { mutableStateOf(MainTab.Home) }

        return MainScreen.State(selectedTab) { event ->
            when (event) {
                is MainScreen.Event.TabSelected -> {
                    selectedTab = event.tab
                }
            }
        }
    }

    class Factory : Presenter.Factory {
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? = if (screen is MainScreen) MainPresenter(navigator) else null
    }
}
