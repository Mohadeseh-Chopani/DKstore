package com.example.digikala.ui.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.digikala.data.repository.HomeRepository
import com.example.digikala.domain.models.home.HomeBanners
import com.example.digikala.domain.models.home.HomeFeedSection
import com.example.digikala.domain.models.home.HomePageData
import com.example.digikala.domain.models.home.HomeScreenEvent
import com.example.digikala.domain.models.home.HomeScreenState
import com.example.digikala.domain.models.home.MainBanner
import com.example.digikala.utils.NetworkState
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModel(
    private val homeRepository: HomeRepository,
    private val banners: HomeBanners = defaultHomeBanners()
) : ViewModel() {

    private val retryTrigger = MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    val homeState: StateFlow<HomeScreenState> =
        retryTrigger
            .onStart { emit(Unit) }
            .flatMapLatest {
                homeRepository.getHomePageData()
                    .map<HomePageData, NetworkState<HomePageData>> { NetworkState.Success(it) }
                    .onStart { emit(NetworkState.Loading) }
                    .catch { emit(NetworkState.Failure(it)) }
            }
            .map { networkState -> mapNetworkStateToUiState(networkState, banners) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(300_000),
                initialValue = HomeScreenState(isLoading = true)
            )

    fun onEvent(event: HomeScreenEvent) {
        when (event) {
            HomeScreenEvent.OnRetryClicked -> retryTrigger.tryEmit(Unit)
        }
    }

    companion object {
        private const val DEFAULT_SLIDER_INTERVAL_MS = 5000L

        internal fun mapNetworkStateToUiState(
            networkState: NetworkState<HomePageData>,
            banners: HomeBanners = defaultHomeBanners()
        ): HomeScreenState {
            return when (networkState) {
                is NetworkState.Uninitialized -> HomeScreenState()
                is NetworkState.Loading -> HomeScreenState(isLoading = true)
                is NetworkState.Success -> HomeScreenState(
                    sections = buildHomeSections(networkState.data, banners)
                )

                is NetworkState.Failure -> HomeScreenState(error = "خطا در دریافت اطلاعات")
                is NetworkState.UnSuccess -> HomeScreenState(error = "عملیات ناموفق بود")
            }
        }

        internal fun buildHomeSections(
            data: HomePageData,
            banners: HomeBanners
        ): List<HomeFeedSection> {
            val result = data.result
            return buildList {
                add(
                    HomeFeedSection.BannerSlider(
                        id = "top_banner_slider",
                        banners = banners.topSliderBanners,
                        intervalMillis = DEFAULT_SLIDER_INTERVAL_MS,
                        disableIndicator = false
                    )
                )

                result.trending.takeIf {
                    it.title != null && !it.products.isNullOrEmpty()
                }?.let {
                    add(
                        HomeFeedSection.TrendingProducts(
                            id = "trending_products",
                            title = it.title,
                            products = it.products
                        )
                    )
                }

                add(
                    HomeFeedSection.PromoGrid(
                        id = "promo_grid",
                        imageUrls = banners.promoGridUrls
                    )
                )

                result.selling_and_sales.takeIf {
                    it.title != null && !it.products.isNullOrEmpty()
                }?.let {
                    add(
                        HomeFeedSection.SellingAndSalesProducts(
                            id = "selling_and_sales",
                            title = it.title,
                            products = it.products
                        )
                    )
                }

                add(
                    HomeFeedSection.BannerSlider(
                        id = "mid_banner_1",
                        banners = banners.midSlider1,
                        intervalMillis = DEFAULT_SLIDER_INTERVAL_MS,
                        disableIndicator = true,
                        showSpacerAfter = true
                    )
                )

                add(HomeFeedSection.Home1Section(id = "home_1", data = result.home_1))
                add(HomeFeedSection.Home2Section(id = "home_2", data = result.home_2))

                add(
                    HomeFeedSection.BannerSlider(
                        id = "mid_banner_2",
                        banners = banners.midSlider2,
                        intervalMillis = DEFAULT_SLIDER_INTERVAL_MS,
                        disableIndicator = true,
                        showSpacerAfter = true
                    )
                )

                add(HomeFeedSection.Home3Section(id = "home_3", data = result.home_3))
                add(HomeFeedSection.Home4Section(id = "home_4", data = result.home_4))
                add(HomeFeedSection.Home5Section(id = "home_5", data = result.home_5))

                add(
                    HomeFeedSection.BannerSlider(
                        id = "mid_banner_3",
                        banners = banners.midSlider3,
                        intervalMillis = DEFAULT_SLIDER_INTERVAL_MS,
                        disableIndicator = true,
                        showSpacerAfter = true
                    )
                )

                add(HomeFeedSection.Home6Section(id = "home_6", data = result.home_6))
                add(HomeFeedSection.Home7Section(id = "home_7", data = result.home_7))
                add(HomeFeedSection.Home8Section(id = "home_8", data = result.home_8))
            }
        }

        internal fun defaultHomeBanners(): HomeBanners = HomeBanners(
            topSliderBanners = listOf(
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/6e26ffb1409146c66323c6922f536e67dc85f749_1753358489.jpg?x-oss-process=image/quality,q_95/format,webp"
                ),
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/1291440b2c6fdee179ff01d64bafd9b5183db62e_1748860407.gif?x-oss-process=image?x-oss-process=image/format,webp"
                ),
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/89efab84c23fcff32ff4d5aae5e9e0b0b65966af_1753197330.gif?x-oss-process=image?x-oss-process=image/format,webp"
                ),
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/be2f58f5e1d8e49f38a053ead001fb745fe189b9_1750085414.jpg?x-oss-process=image/quality,q_95/format,webp"
                ),
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/b69f5454f14b538e95992a3fa36e39e1081a4375_1753285527.jpg?x-oss-process=image/quality,q_95/format,webp"
                ),
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/181f9d328d5f30563400d206d2d9a0b24f8894c6_1753272068.gif?x-oss-process=image?x-oss-process=image/format,webp"
                )
            ),
            promoGridUrls = listOf(
                "https://dkstatics-public.digikala.com/digikala-adservice-banners/f70da287099a22737b5f64e61c22b781ff944a7b_1748439804.jpg?x-oss-process=image/quality,q_95/format,webp",
                "https://dkstatics-public.digikala.com/digikala-adservice-banners/93fb8ac79eadb3878f703c8e506db69275374b3c_1749648799.jpg?x-oss-process=image/quality,q_95/format,webp",
                "https://dkms.digikala.com/static/files/3ea4f643.jpg?x-oss-process=image/format,webp",
                "https://dkstatics-public.digikala.com/digikala-adservice-banners/e02d45093f1821d5be48699f5de8da7b22de4b37_1749281511.jpg?x-oss-process=image/quality,q_95/format,webp"
            ),
            midSlider1 = listOf(
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/1d06d8497571cf7277cb015266f88710beddf72d_1752493561.jpg?x-oss-process=image/quality,q_95/format,webp"
                )
            ),
            midSlider2 = listOf(
                MainBanner(
                    "https://dkstatics-public.digikala.com/digikala-adservice-banners/4cdbf0a119a2533845a71579bd76c69e4d71d50c_1753246787.jpg?x-oss-process=image/quality,q_95/format,webp"
                )
            ),
            midSlider3 = listOf(
                MainBanner(
                    "https://www.digikala.com/mag/wp-content/uploads/2025/03/Pistachio1.jpg"
                )
            )
        )
    }
}
