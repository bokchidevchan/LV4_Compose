package com.bokchi.lv4_compose.screen.home

import android.os.Parcelable
import com.bokchi.lv4_compose.model.Banner
import com.bokchi.lv4_compose.model.Email
import com.bokchi.lv4_compose.model.Notice
import com.slack.circuit.runtime.CircuitUiState
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
object HomeScreen : Screen, Parcelable {
    data class State(
        val banners: List<Banner> = emptyList(),
        val emails: List<Email> = emptyList(),
        val notices: List<Notice> = emptyList(),
        val isLoading: Boolean = true,
        val eventSink: (Event) -> Unit
    ) : CircuitUiState

    sealed class Event {
        data class BannerClicked(val banner: Banner) : Event()
        data class EmailClicked(val email: Email) : Event()
        data class NoticeClicked(val notice: Notice) : Event()
        object Reload : Event() // 새로고침 추가
    }
}
