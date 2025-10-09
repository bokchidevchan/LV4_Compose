package com.bokchi.lv4_compose.screen.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.slack.circuit.overlay.Overlay
import com.slack.circuit.overlay.OverlayNavigator

/**
 * 검색 필터를 선택하는 BottomSheet Overlay
 */
 data class SearchFilterOverlay(
    val currentFilter: String
) : Overlay<String> {

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    override fun Content(navigator: OverlayNavigator<String>) {
        ModalBottomSheet(
            onDismissRequest = { navigator.finish(currentFilter) },
        ) {
            val filters = listOf("전체", "제목", "내용", "작성자")
            Column(modifier = Modifier.padding(16.dp)) {
                Text("검색 필터 선택", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.padding(6.dp))
                filters.forEach { filter ->
                    Text(
                        text = filter,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navigator.finish(filter) }
                            .padding(vertical = 12.dp),
                        color = if (filter == currentFilter)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
