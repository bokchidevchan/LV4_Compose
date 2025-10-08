package com.bokchi.lv4_compose.screen.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.rememberCoroutineScope
import com.bokchi.lv4_compose.data.HomeRepository
import com.bokchi.lv4_compose.model.Banner
import com.bokchi.lv4_compose.model.Email
import com.bokchi.lv4_compose.model.Notice
import com.bokchi.lv4_compose.screen.detail.DetailScreen
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen
import kotlinx.coroutines.launch

class HomePresenter(
    private val navigator: Navigator,
    private val repo: HomeRepository = HomeRepository
) : Presenter<HomeScreen.State> {

    @Composable
    override fun present(): HomeScreen.State {

        var banners by remember { mutableStateOf<List<Banner>>(emptyList()) }
        var emails by remember { mutableStateOf<List<Email>>(emptyList()) }
        var notices by remember { mutableStateOf<List<Notice>>(emptyList()) }
        var isLoading by remember { mutableStateOf(true) }
        val scope = rememberCoroutineScope()

        suspend fun loadData(forceRefresh: Boolean = false) {
            isLoading = true
            banners = repo.fetchBanners(forceRefresh)
            emails = repo.fetchPopularEmails(forceRefresh)
            notices = repo.fetchNotices(forceRefresh)
            isLoading = false
        }

        LaunchedEffect(Unit) {
            loadData(forceRefresh = false)
        }

        return HomeScreen.State(
            banners = banners,
            emails = emails,
            notices = notices,
            isLoading = isLoading
        ) { event ->
            when (event) {
                is HomeScreen.Event.BannerClicked ->
                    navigator.goTo(DetailScreen(event.banner.title, event.banner.imageUrl))
                is HomeScreen.Event.EmailClicked ->
                    navigator.goTo(DetailScreen(event.email.title, event.email.content))
                is HomeScreen.Event.NoticeClicked ->
                    navigator.goTo(DetailScreen(event.notice.title, event.notice.content))
                is HomeScreen.Event.Reload -> {
                    scope.launch { loadData(forceRefresh = true) }
                }
            }
        }
    }

    class Factory : Presenter.Factory {
        override fun create(screen: Screen, navigator: Navigator, context: CircuitContext): Presenter<*>? =
            if (screen is HomeScreen) HomePresenter(navigator) else null
    }
}
