package com.bokchi.lv4_compose.category

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.bokchi.lv4_compose.overlay.CategoryBottomSheetOverlay
import com.slack.circuit.overlay.OverlayEffect
import com.slack.circuit.runtime.CircuitContext
import com.slack.circuit.runtime.Navigator
import com.slack.circuit.runtime.screen.Screen
import com.slack.circuit.runtime.presenter.Presenter

class CategoryPresenter : Presenter<CategoryState> {
    @Composable
    override fun present(): CategoryState {
        var selectedCategory by remember { mutableStateOf("선택되지 않음") }
        var showBottomSheet by remember { mutableStateOf(false) }

        if (showBottomSheet) {
            OverlayEffect {
                val result = show(CategoryBottomSheetOverlay("카테고리를 선택해주세요"))
                if (result != "취소") {
                    selectedCategory = result
                }
                showBottomSheet = false
            }
        }

        return CategoryState(
            selectedCategory = selectedCategory,
            onSelectClick = { showBottomSheet = true }
        )
    }

    class Factory : Presenter.Factory {
        override fun create(
            screen: Screen,
            navigator: Navigator,
            context: CircuitContext
        ): Presenter<*>? = when (screen) {
            is CategoryScreen -> CategoryPresenter()
            else -> null
        }
    }
}
