package com.bokchi.lv4_compose.screen.detail

import androidx.compose.runtime.*
import com.bokchi.lv4_compose.data.EmailRepository
import com.bokchi.lv4_compose.model.Email
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class DetailPresenter(
    private val screen: DetailScreen,
    private val navigator: Navigator,
    private val repo: EmailRepository
) : Presenter<DetailScreen.State> {

    @Composable
    override fun present(): DetailScreen.State {
        var email by remember { mutableStateOf<Email?>(null) }

        LaunchedEffect(screen.emailId) {
            email = repo.getEmail(screen.emailId)
        }

        return DetailScreen.State(email) { event ->
            when (event) {
                DetailScreen.Event.BackClicked -> navigator.pop()
            }
        }
    }

    class Factory(private val repo: EmailRepository) : Presenter.Factory { // Presenter 를 어떻게 구현할지 정의
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? =
            if (screen is DetailScreen) DetailPresenter(screen, navigator, repo) else null
    }
}

