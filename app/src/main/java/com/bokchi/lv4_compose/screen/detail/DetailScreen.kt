package com.bokchi.lv4_compose.screen.detail

import android.os.Parcelable
import com.slack.circuit.runtime.screen.Screen
import kotlinx.parcelize.Parcelize

@Parcelize
data class DetailScreen(
    val title: String,
    val content: String
) : Screen, Parcelable

