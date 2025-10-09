package com.bokchi.lv4_compose.screen.mail

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.slack.circuit.overlay.Overlay
import com.slack.circuit.overlay.OverlayNavigator

/**
 * 메일 삭제 확인 다이얼로그 Overlay
 */
 data class MailDeleteConfirmOverlay(
    val emailTitle: String
) : Overlay<Boolean> {

    @Composable
    override fun Content(navigator: OverlayNavigator<Boolean>) {
        AlertDialog(
            onDismissRequest = { navigator.finish(false) },
            title = { Text("삭제 확인") },
            text = { Text("[$emailTitle 메일을 삭제하시겠습니까?") },
            confirmButton = {
                TextButton(onClick = { navigator.finish(true) }) {
                    Text("삭제")
                }
            },
            dismissButton = {
                TextButton(onClick = { navigator.finish(false) }) {
                    Text("취소")
                }
            }
        )
    }
}

