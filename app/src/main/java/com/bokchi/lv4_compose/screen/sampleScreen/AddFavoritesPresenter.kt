package com.bokchi.lv4_compose.screen.sampleScreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import kotlinx.coroutines.delay

class AddFavoritesPresenter(
    private val screen: AddFavoritesScreen,
    private val navigator: Navigator
) : Presenter<AddFavoritesScreen.State> {

    @Composable
    override fun present(): AddFavoritesScreen.State {
        var isLoading by remember { mutableStateOf(true) }
        var data by remember { mutableStateOf<String?>(null) }

        // UUID 기반 더미 API 호출 시뮬레이션
        LaunchedEffect(screen.externalId) {
            delay(1500L) // 1.5초 로딩
            data = "서버에서 받아온 데이터 for ID: ${screen.externalId.toString().take(8)}"
            isLoading = false
        }

        return AddFavoritesScreen.State(
            isLoading = isLoading,
            data = data,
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
