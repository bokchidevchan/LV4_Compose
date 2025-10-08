package com.bokchi.lv4_compose.screen.home

import android.os.Parcelable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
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
    }
}
