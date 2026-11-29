package com.example.digikala.ui.app

import androidx.compose.runtime.Immutable

@Immutable
sealed interface TopBarState {
    object Hidden : TopBarState
    object HomeSearch : TopBarState
    data class TitleWithBack(val title: String) : TopBarState
    data class TitleWithClose(val title: String = "") : TopBarState
    object SearchPageBar : TopBarState
}

@Immutable
data class AppUiState(
    val currentRoute: String? = null,
    val isBottomBarVisible: Boolean = true,
    val topBarState: TopBarState = TopBarState.HomeSearch
)
