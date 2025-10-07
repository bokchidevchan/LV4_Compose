package com.bokchi.lv4_compose.screen.nested

import com.slack.circuit.foundation.NavEvent
import com.slack.circuit.runtime.Navigator

/**
 * Nested Presenter에서 전달되는 NavEvent를 실제 Navigator 호출로 변환하는 확장 함수.
 */
fun Navigator.onNavEvent(event: NavEvent) {
    when (event) {
        is NavEvent.Pop -> pop(event.result)
        is NavEvent.GoTo -> goTo(event.screen)
        is NavEvent.ResetRoot -> resetRoot(
            event.newRoot,
            saveState = event.saveState,
            restoreState = event.restoreState
        )
    }
}
