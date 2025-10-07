package com.bokchi.lv4_compose.overlay

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.slack.circuit.overlay.Overlay
import com.slack.circuit.overlay.OverlayNavigator

data class CategoryBottomSheetOverlay(
    val title: String
) : Overlay<String> {
    @Composable
    override fun Content(navigator: OverlayNavigator<String>) {
        Box(modifier = Modifier.fillMaxSize()) {
            // 바깥쪽 scrim: 탭 시 취소
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(Color.Black.copy(alpha = 0.32f))
                    .clickable { navigator.finish("취소") }
            )

            // 시트 영역
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    tonalElevation = 8.dp,
                    shape = MaterialTheme.shapes.large
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = title, style = MaterialTheme.typography.titleLarge)
                        Spacer(Modifier.height(12.dp))

                        val categories = listOf("식비", "교통", "쇼핑", "기타")
                        categories.forEach { category ->
                            Text(
                                text = category,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { navigator.finish(category) }
                                    .padding(vertical = 12.dp)
                            )
                        }

                        Spacer(Modifier.height(8.dp))
                        TextButton(onClick = { navigator.finish("취소") }) {
                            Text("닫기")
                        }
                    }
                }
            }
        }
    }
}

