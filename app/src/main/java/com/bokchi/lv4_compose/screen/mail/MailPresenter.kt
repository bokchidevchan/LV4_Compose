package com.bokchi.lv4_compose.screen.mail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.bokchi.lv4_compose.data.HomeRepository
import com.bokchi.lv4_compose.model.Email
import com.bokchi.lv4_compose.screen.detail.DetailScreen
import com.slack.circuit.overlay.OverlayEffect
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import kotlinx.coroutines.launch

class MailPresenter(
    private val navigator: Navigator,
    private val repo: HomeRepository = HomeRepository
) : Presenter<MailScreen.State> {

    @Composable
    override fun present(): MailScreen.State {
        var emails by remember { mutableStateOf<List<Email>>(emptyList()) }
        var isLoading by remember { mutableStateOf(true) }
        val scope = rememberCoroutineScope()

        // 삭제 확인 Overlay 트리거 상태
        var pendingDelete by remember { mutableStateOf<Email?>(null) }

        LaunchedEffect(Unit) {
            isLoading = true
            emails = repo.fetchPopularEmails()
            isLoading = false
        }

        // Overlay 처리
        val emailToDelete = pendingDelete
        if (emailToDelete != null) {
            OverlayEffect {
                val confirmed = runCatching {
                    show<Boolean>(MailDeleteConfirmOverlay(emailToDelete.title))
                }.getOrDefault(false)
                if (confirmed) {
                    emails = emails.filterNot { it.id == emailToDelete.id }
                }
                pendingDelete = null
            }
        }

        return MailScreen.State(
            emails = emails,
            isLoading = isLoading,
        ) { event ->
            when (event) {
                is MailScreen.Event.EmailClicked ->
                    navigator.goTo(DetailScreen(event.email.title, event.email.content))

                is MailScreen.Event.DeleteRequest -> {
                    pendingDelete = event.email
                }

                is MailScreen.Event.Reload -> {
                    scope.launch {
                        isLoading = true
                        emails = repo.fetchPopularEmails(forceRefresh = true)
                        isLoading = false
                    }
                }
            }
        }
    }

    class Factory : Presenter.Factory {
        override fun create(screen: Screen, navigator: Navigator, context: CircuitContext): Presenter<*>? =
            if (screen is MailScreen) MailPresenter(navigator) else null
    }
}
