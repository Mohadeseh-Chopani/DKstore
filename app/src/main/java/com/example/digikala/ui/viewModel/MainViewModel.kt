package com.example.digikala.ui.viewModel

import androidx.lifecycle.ViewModel
import com.example.digikala.utils.Const
import com.example.digikala.ui.app.AppUiState
import com.example.digikala.ui.app.TopBarState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        AppUiState(
            currentRoute = Const.HOME,
            isBottomBarVisible = true,
            topBarState = TopBarState.HomeSearch
        )
    )
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    fun onRouteChanged(route: String?) {
        if (route == _uiState.value.currentRoute) return
        _uiState.update {
            it.copy(
                currentRoute = route,
                isBottomBarVisible = isBottomBarVisibleForRoute(route),
                topBarState = getTopBarStateForRoute(route)
            )
        }
    }

    fun isBottomBarVisibleForRoute(route: String?): Boolean {
        return when (route) {
            Const.PRODUCT_DETAILS,
            "${Const.SEARCH}/{query}",
            "${Const.SHOW_MORE}/{query}",
            Const.TECHNICAL_INFORMATION -> false
            else -> true
        }
    }

    fun getTopBarStateForRoute(route: String?): TopBarState {
        return when (route) {
            Const.HOME -> TopBarState.HomeSearch
            Const.PRODUCT_DETAILS -> TopBarState.TitleWithClose("")
            Const.TECHNICAL_INFORMATION -> TopBarState.TitleWithBack(Const.TECHNICAL_INFORMATION)
            "${Const.SHOW_MORE}/{query}" -> TopBarState.TitleWithBack(Const.SHOW_MORE)
            "${Const.SEARCH}/{query}" -> TopBarState.SearchPageBar
            Const.PROFILE -> TopBarState.TitleWithClose("")
            else -> TopBarState.Hidden
        }
    }
}
