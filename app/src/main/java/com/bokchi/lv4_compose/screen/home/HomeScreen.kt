package com.bokchi.lv4_compose.screen.home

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
import kotlinx.coroutines.delay

@Composable
fun HomeUi(modifier: Modifier = Modifier) {

    val bannerImages = listOf(
        "https://picsum.photos/800/300?random=1",
        "https://picsum.photos/800/300?random=2",
        "https://picsum.photos/800/300?random=3"
    )

    val pagerState = rememberPagerState(initialPage = 0, pageCount = { bannerImages.size })

    val popularEmails = remember {
        listOf(
            "우리팀 소식 📨",
            "Google 개발자 뉴스레터 🚀",
            "Android Weekly 🧩",
            "GitHub 알림 ⚙️",
            "Notion 업데이트 ✨"
        )
    }

    // 자동 슬라이드
    LaunchedEffect(pagerState) {
        while (true) {
            delay(3000)
            val next = (pagerState.currentPage + 1) % bannerImages.size
            pagerState.animateScrollToPage(next)
        }
    }

    Surface(modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 48.dp)
        ) {
            // 배너 영역
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                    ) { page ->
                        Image(
                            painter = rememberAsyncImagePainter(bannerImages[page]),
                            contentDescription = "배너 이미지",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                    // 직접 Indicator 구현
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        repeat(bannerImages.size) { index ->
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

            // 인기 메일 섹션
            item {
                Text(
                    text = "인기 메일 📬",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            items(popularEmails) { email ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = email,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 오늘의 추천
            item {
                Column(Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = "오늘의 추천 ✨",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
                        )
                    ) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                "AI 메일 정리 기능을 써보세요!",
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "중요한 메일을 자동으로 분류하고, 하루 요약을 만들어줍니다 💡",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }

            // 공지 / 업데이트 정보
            item {
                Column(Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = "앱 소식 📰",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text("📢 새로운 버전이 출시되었습니다!", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Text("이제 다크 모드가 추가되고, 성능이 개선되었습니다.")
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "자세히 보기 →",
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Footer
            item {
                Text(
                    text = "SignalMail v1.0.0\n© 2025 HabitFactory, All Rights Reserved.",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
