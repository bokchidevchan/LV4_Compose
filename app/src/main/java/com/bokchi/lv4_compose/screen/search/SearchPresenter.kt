package com.bokchi.lv4_compose.screen.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.derivedStateOf
import com.bokchi.lv4_compose.data.HomeRepository
import com.bokchi.lv4_compose.model.Email
import com.bokchi.lv4_compose.screen.search.SearchState.Event
import com.bokchi.lv4_compose.screen.detail.DetailScreen
import com.slack.circuit.overlay.OverlayEffect
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter
import com.slack.circuit.runtime.screen.Screen

class SearchPresenter(
    private val navigator: Navigator,
    private val repo: HomeRepository = HomeRepository
) : Presenter<SearchState> {

    @Composable
    override fun present(): SearchState {
        var query by remember { mutableStateOf("") }
        var selectedFilter by remember { mutableStateOf("전체") }
        var showFilter by remember { mutableStateOf(false) }
        var allEmails by remember { mutableStateOf<List<Email>>(emptyList()) }
        var isLoading by remember { mutableStateOf(false) }

        // 최초 데이터 로드
        LaunchedEffect(Unit) {
            isLoading = true
            allEmails = repo.fetchPopularEmails()
            isLoading = false
        }

        // Overlay 표시 및 결과 처리
        if (showFilter) {
            OverlayEffect {
                val result = runCatching {
                    show<String>(SearchFilterOverlay(selectedFilter))
                }.getOrNull()
                if (result != null) {
                    selectedFilter = result
                }
                showFilter = false
            }
        }

        // 필터링된 결과 계산
        val results by remember(query, selectedFilter, allEmails) {
            derivedStateOf {
                if (query.isBlank()) return@derivedStateOf allEmails
                val q = query.trim().lowercase()
                when (selectedFilter) {
                    "전체" -> allEmails.filter { it.title.contains(q, true) || it.content.contains(q, true) }
                    "제목" -> allEmails.filter { it.title.contains(q, true) }
                    "내용" -> allEmails.filter { it.content.contains(q, true) }
                    "작성자" -> {
                        // 현재 Email 모델에 작성자 정보가 없어 전체 검색으로 대체
                        allEmails.filter { it.title.contains(q, true) || it.content.contains(q, true) }
                    }
                    else -> allEmails
                }
            }
        }

        return SearchState(
            query = query,
            selectedFilter = selectedFilter,
            showFilter = showFilter,
            results = results,
            isLoading = isLoading,
        ) { event ->
            when (event) {
                is Event.QueryChanged -> query = event.newQuery
                is Event.FilterClick -> showFilter = true
                is Event.FilterSelected -> selectedFilter = event.filter
                is Event.EmailClicked -> navigator.goTo(DetailScreen(event.email.title, event.email.content))
            }
        }
    }

    class Factory : Presenter.Factory {
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? = if (screen is SearchScreen) SearchPresenter(navigator) else null
    }
}
