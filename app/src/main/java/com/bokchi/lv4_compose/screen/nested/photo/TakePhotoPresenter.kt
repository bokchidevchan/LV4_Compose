package com.bokchi.lv4_compose.screen.nested

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.presenter.Presenter

class TakePhotoPresenter(private val navigator: Navigator) : Presenter<TakePhotoScreen.State> {
    @Composable
    override fun present(): TakePhotoScreen.State {
        val (uri, setUri) = remember { mutableStateOf<String?>(null) }
        return TakePhotoScreen.State(
            onTakePhoto = {
                // 실제 구현에서는 카메라 촬영 후 Uri를 생성/반환합니다.
                val resultUri = uri ?: "content://photo/12345".also { setUri(it) }
                navigator.pop(result = TakePhotoScreen.Result(resultUri))
            }
        )
    }
}
