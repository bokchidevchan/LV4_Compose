package com.bokchi.lv4_compose.screen.inbox

import androidx.compose.runtime.*
import com.bokchi.lv4_compose.data.EmailRepository
import com.bokchi.lv4_compose.model.Email
import com.bokchi.lv4_compose.screen.detail.DetailScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class InboxPresenter(
    private val navigator: Navigator,
    private val repository: EmailRepository
) : Presenter<InboxScreen.State> {

    @Composable
    override fun present(): InboxScreen.State {
        var emails by remember { mutableStateOf(emptyList<Email>()) }

        LaunchedEffect(Unit) {
            emails = repository.getEmails()
        }

        return InboxScreen.State(emails) { event ->
            when (event) {
                is InboxScreen.Event.EmailClicked -> {
                    navigator.goTo(DetailScreen(event.emailId))
                }
            }
        }
    }

    class Factory(private val repo: EmailRepository) : Presenter.Factory { // Presenter 를 어떻게 구현할지 정의
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? =
            if (screen is InboxScreen) InboxPresenter(navigator, repo) else null
    }
}

