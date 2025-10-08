package com.bokchi.lv4_compose.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.delay
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun HomeUi(state: HomeScreen.State, modifier: Modifier = Modifier) {

    val pullRefreshState = rememberPullRefreshState(
        refreshing = state.isLoading,
        onRefresh = { state.eventSink(HomeScreen.Event.Reload) } // 새로고침 트리거
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("홈") },
                actions = {
                    IconButton(onClick = { state.eventSink(HomeScreen.Event.Reload) }) {
                        Icon(Icons.Filled.Refresh, contentDescription = "새로고침")
                    }
                },
                windowInsets = WindowInsets(0)
            )
        },
        contentWindowInsets = WindowInsets(0)
    ) { padding ->
        if (state.isLoading) {
            Box(modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        // ✅ Compose 공식 Pager 사용
        val pagerState = rememberPagerState(
            initialPage = 0,
            pageCount = { state.banners.size }
        )

        // 자동 슬라이드
        LaunchedEffect(pagerState, state.banners.size) {
            while (true) {
                delay(3000)
                if (state.banners.isNotEmpty()) {
                    val next = (pagerState.currentPage + 1) % state.banners.size
                    pagerState.animateScrollToPage(next)
                }
            }
        }

        Box(
            modifier = modifier
                .fillMaxSize()
                .pullRefresh(pullRefreshState) // 여기서 당겨서 새로고침 기능 활성화
        ) {
            LazyColumn(
                modifier = modifier.fillMaxSize().padding(padding),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 48.dp)
            )
            {
                // 배너
                if (state.banners.isNotEmpty()) {
                    item {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            HorizontalPager(
                                state = pagerState,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                            ) { page ->
                                val banner = state.banners[page]
                                Image(
                                    painter = rememberAsyncImagePainter(banner.imageUrl),
                                    contentDescription = banner.title,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clickable {
                                            state.eventSink(HomeScreen.Event.BannerClicked(banner))
                                        },
                                    contentScale = ContentScale.Crop
                                )
                            }

                            // 페이지 인디케이터 (간단한 점 표시)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                repeat(state.banners.size) { index ->
                                    val color =
                                        if (pagerState.currentPage == index)
                                            MaterialTheme.colorScheme.primary
                                        else
                                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)

                                    Box(
                                        modifier = Modifier
                                            .padding(4.dp)
                                            .size(if (pagerState.currentPage == index) 10.dp else 8.dp)
                                            .background(color, shape = MaterialTheme.shapes.small)
                                    )
                                }
                            }
                        }
                    }
                }

                // 공지사항
                if (state.notices.isNotEmpty()) {
                    item {
                        Text(
                            text = "공지사항 📢",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                    items(state.notices) { notice ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .clickable { state.eventSink(HomeScreen.Event.NoticeClicked(notice)) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(notice.title, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }

                // 인기 메일
                if (state.emails.isNotEmpty()) {
                    item {
                        Text(
                            text = "인기 메일 📬",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }

                    items(state.emails) { email ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .clickable { state.eventSink(HomeScreen.Event.EmailClicked(email)) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(16.dp)
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(email.title, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    }
                }
            }
        }


    }
}
