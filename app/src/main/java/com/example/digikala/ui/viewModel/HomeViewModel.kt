package com.example.digikala.ui.viewModel

import androidx.compose.foundation.lazy.LazyListState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.digikala.domain.models.home.HomePageData
import com.example.digikala.domain.models.home.HomeScreenState
import com.example.digikala.data.repository.HomeRepositoryImp
import com.example.digikala.utils.NetworkState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(val homeRepositoryImp: HomeRepositoryImp) : ViewModel() {

    val productListState = LazyListState()

    val homeState: StateFlow<HomeScreenState> =
            homeRepositoryImp.getHomePageData()
                .map<HomePageData, NetworkState<HomePageData>> { NetworkState.Success(it) }
                .onStart { emit(NetworkState.Loading) }
                .catch { emit(NetworkState.Failure(it)) }
                .map { networkState ->
                    when (networkState) {
                        is NetworkState.Uninitialized -> HomeScreenState()
                        is NetworkState.Loading -> HomeScreenState(isLoading = true)
                        is NetworkState.Success -> HomeScreenState(homeData = networkState.data)
                        is NetworkState.Failure -> HomeScreenState(error = "خطا در دریافت اطلاعات")
                        is NetworkState.UnSuccess -> HomeScreenState(error = "عملیات ناموفق بود")
                    }
                }
                .stateIn(
                    scope = viewModelScope,
                    started = SharingStarted.WhileSubscribed(300000),
                    initialValue = HomeScreenState(isLoading = true)
                )
}