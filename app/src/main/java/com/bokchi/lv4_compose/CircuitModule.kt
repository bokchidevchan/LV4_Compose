package com.bokchi.lv4_compose

import com.bokchi.lv4_compose.screen.detail.DetailPresenter
import com.bokchi.lv4_compose.screen.detail.DetailScreen
import com.bokchi.lv4_compose.screen.detail.DetailUi
import com.bokchi.lv4_compose.screen.detail.DetailUiState
import com.bokchi.lv4_compose.screen.home.HomePresenter
import com.bokchi.lv4_compose.screen.home.HomeScreen
import com.bokchi.lv4_compose.screen.home.HomeUi
import com.bokchi.lv4_compose.screen.main.MainPresenter
import com.bokchi.lv4_compose.screen.main.MainScreen
import com.bokchi.lv4_compose.screen.main.MainUi
import com.bokchi.lv4_compose.screen.search.SearchPresenter
import com.bokchi.lv4_compose.screen.search.SearchScreen
import com.bokchi.lv4_compose.screen.search.SearchState
import com.bokchi.lv4_compose.screen.search.SearchUi
import com.bokchi.lv4_compose.screen.mail.MailPresenter
import com.bokchi.lv4_compose.screen.mail.MailScreen
import com.bokchi.lv4_compose.screen.mail.MailUi
import com.bokchi.lv4_compose.screen.setting.SettingPresenter
import com.bokchi.lv4_compose.screen.setting.SettingScreen
import com.bokchi.lv4_compose.screen.setting.SettingUi
import com.slack.circuit.foundation.Circuit

fun provideAppCircuit(): Circuit {
    return Circuit.Builder()
        .installMain()
        .installHome()
        .installSearch()
        .installMail()
        .installSetting()
        .installDetail()
        .build()
}

// 아래는 화면별 등록을 위한 Circuit.Builder 확장 함수들입니다.
private fun Circuit.Builder.installMain(): Circuit.Builder = apply {
    addPresenterFactory(MainPresenter.Factory())
    addUi<MainScreen, MainScreen.State> { state, modifier ->
        MainUi(state, modifier)
    }
}

private fun Circuit.Builder.installHome(): Circuit.Builder = apply {
    addPresenterFactory(HomePresenter.Factory())
    addUi<HomeScreen, HomeScreen.State> { state, modifier ->
        HomeUi(state, modifier)
    }
}

private fun Circuit.Builder.installSearch(): Circuit.Builder = apply {
    addPresenterFactory(SearchPresenter.Factory())
    addUi<SearchScreen, SearchState> { state, modifier ->
        SearchUi(state, modifier)
    }
}

private fun Circuit.Builder.installMail(): Circuit.Builder = apply {
    addPresenterFactory(MailPresenter.Factory())
    addUi<MailScreen, MailScreen.State> { state, modifier ->
        MailUi(state, modifier)
    }
}

private fun Circuit.Builder.installSetting(): Circuit.Builder = apply {
    addPresenterFactory(SettingPresenter.Factory())
    addUi<SettingScreen, SettingScreen.State> { state, modifier ->
        SettingUi(state, modifier)
    }
}

private fun Circuit.Builder.installDetail(): Circuit.Builder = apply {
    addPresenterFactory(DetailPresenter.Factory())
    addUi<DetailScreen, DetailUiState> { state, modifier ->
        DetailUi(state, modifier)
    }
}
