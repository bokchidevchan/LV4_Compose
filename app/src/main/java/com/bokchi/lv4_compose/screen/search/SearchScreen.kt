package com.bokchi.lv4_compose.screen.search

import android.os.Parcelable
import com.bokchi.lv4_compose.model.Email
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object SearchScreen : Screen, Parcelable

data class SearchState(
    val query: String = "",
    val selectedFilter: String = "전체",
    val showFilter: Boolean = false,
    // Repository 데이터를 표시하기 위한 확장 필드
    val results: List<Email> = emptyList(),
    val isLoading: Boolean = false,
    val eventSink: (Event) -> Unit = {}
) : CircuitUiState {
    sealed interface Event {
        data class QueryChanged(val newQuery: String) : Event
        data object FilterClick : Event
        data class FilterSelected(val filter: String) : Event
        data class EmailClicked(val email: Email) : Event // 새로 추가: 아이템 클릭 이벤트
    }
}
