package com.bokchi.lv4_compose.screen.search

import androidx.compose.runtime.Composable
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class SearchPresenter : Presenter<SearchState> {
    @Composable
    override fun present(): SearchState = SearchState()

    class Factory : Presenter.Factory {
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? = if (screen is SearchScreen) SearchPresenter() else null
    }
}

