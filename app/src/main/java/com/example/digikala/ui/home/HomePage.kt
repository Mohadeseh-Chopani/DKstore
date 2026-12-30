package com.example.digikala.ui.home

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.digikala.domain.models.home.HomeFeedSection
import com.example.digikala.domain.models.home.HomeScreenEvent
import com.example.digikala.domain.models.home.HomeScreenState
import com.example.digikala.ui.ImageSlider
import com.example.digikala.ui.RandomProducts
import com.example.digikala.ui.RowProductList1
import com.example.digikala.ui.RowProductList2
import com.example.digikala.ui.RowProductList3
import com.example.digikala.ui.RowProductList4
import com.example.digikala.ui.RowProductList5
import com.example.digikala.ui.RowProductList6
import com.example.digikala.ui.RowProductList7
import com.example.digikala.ui.RowProductList8
import com.example.digikala.ui.productSliderSellingAndSales
import com.example.digikala.ui.productSliderTrending
import com.example.digikala.ui.searchBox
import com.example.digikala.ui.theme.DigikalaTheme
import com.example.digikala.ui.theme.LightGrayColor
import com.example.digikala.ui.theme.PrimaryColor
import com.example.digikala.ui.theme.White
import com.example.digikala.ui.viewModel.HomeViewModel
import com.example.digikala.utils.MyCustomFont
import com.google.accompanist.pager.ExperimentalPagerApi

private val SEARCH_BAR_HEIGHT = 50.dp
private val SEARCH_HEADER_VERTICAL_PADDING = 8.dp
private val SEARCH_HEADER_TOTAL_HEIGHT = SEARCH_BAR_HEIGHT + (SEARCH_HEADER_VERTICAL_PADDING * 2)

object HomeTestTags {
    const val LOADING = "home_loading"
    const val ERROR = "home_error"
    const val RETRY_BUTTON = "home_retry_button"
    const val FEED_LIST = "home_feed_list"
    const val SEARCH_HEADER = "home_search_header"
}

@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun HomePage(
    homeViewModel: HomeViewModel,
    modifier: Modifier = Modifier
) {
    val homeState by homeViewModel.homeState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val onRetry = remember(homeViewModel) {
        { homeViewModel.onEvent(HomeScreenEvent.OnRetryClicked) }
    }

    HomePageContent(
        homeState = homeState,
        listState = listState,
        onRetry = onRetry,
        modifier = modifier
    )
}

@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun HomePageContent(
    homeState: HomeScreenState,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState(),
    onRetry: (() -> Unit)? = null,
    searchBoxContent: @Composable () -> Unit = { searchBox() }
) {
    val errorMessage = homeState.error

    when {
        homeState.isLoading -> {
            HomeLoadingState(modifier = modifier)
        }

        errorMessage != null -> {
            HomeErrorState(
                message = errorMessage,
                onRetry = onRetry,
                modifier = modifier
            )
        }

        homeState.sections.isNotEmpty() -> {
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .clipToBounds()
            ) {
                HomeFeedList(
                    sections = homeState.sections,
                    listState = listState,
                    contentPadding = PaddingValues(top = SEARCH_HEADER_TOTAL_HEIGHT)
                )

                HomeSearchHeader(
                    listState = listState,
                    searchBoxContent = searchBoxContent,
                    modifier = Modifier.align(Alignment.TopCenter)
                )
            }
        }
    }
}

private const val SEARCH_ANIMATION_DURATION_MS = 150

@Composable
private fun HomeSearchHeader(
    listState: LazyListState,
    searchBoxContent: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    val showThresholdPx = with(LocalDensity.current) {
        SEARCH_HEADER_TOTAL_HEIGHT.roundToPx()
    }
    val isAtTop by remember(listState, showThresholdPx) {
        derivedStateOf {
            listState.firstVisibleItemIndex == 0 &&
                listState.firstVisibleItemScrollOffset < showThresholdPx
        }
    }

    AnimatedVisibility(
        visible = isAtTop,
        enter = fadeIn(animationSpec = tween(durationMillis = SEARCH_ANIMATION_DURATION_MS)) +
            slideInVertically(animationSpec = tween(durationMillis = SEARCH_ANIMATION_DURATION_MS)) { -it },
        exit = fadeOut(animationSpec = tween(durationMillis = SEARCH_ANIMATION_DURATION_MS)) +
            slideOutVertically(animationSpec = tween(durationMillis = SEARCH_ANIMATION_DURATION_MS)) { -it },
        modifier = modifier
            .fillMaxWidth()
            .testTag(HomeTestTags.SEARCH_HEADER)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(White)
                .padding(vertical = SEARCH_HEADER_VERTICAL_PADDING)
        ) {
            searchBoxContent()
        }
    }
}

@Composable
private fun HomeLoadingState(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag(HomeTestTags.LOADING),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = PrimaryColor)
    }
}

@Composable
private fun HomeErrorState(
    message: String,
    onRetry: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .testTag(HomeTestTags.ERROR),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message,
            fontFamily = MyCustomFont,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        if (onRetry != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryColor,
                    contentColor = White
                ),
                modifier = Modifier.testTag(HomeTestTags.RETRY_BUTTON)
            ) {
                Text(
                    text = "تلاش مجدد",
                    fontFamily = MyCustomFont,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.P)
@Composable
private fun HomeFeedList(
    sections: List<HomeFeedSection>,
    listState: LazyListState,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyColumn(
        state = listState,
        contentPadding = contentPadding,
        modifier = modifier
            .fillMaxSize()
            .testTag(HomeTestTags.FEED_LIST)
    ) {
        items(
            items = sections,
            key = { it.id },
            contentType = { it.contentType }
        ) { section ->
            HomeSectionItem(section = section)
        }
    }
}

@RequiresApi(Build.VERSION_CODES.P)
@OptIn(ExperimentalPagerApi::class)
@Composable
private fun HomeSectionItem(section: HomeFeedSection) {
    when (section) {
        is HomeFeedSection.BannerSlider -> ImageSlider(
            images = section.banners,
            intervalMillis = section.intervalMillis,
            disableIndicator = section.disableIndicator
        )

        is HomeFeedSection.TrendingProducts -> productSliderTrending(
            titleHeader = section.title,
            products = section.products
        )

        is HomeFeedSection.PromoGrid -> RandomProducts(section.imageUrls)

        is HomeFeedSection.SellingAndSalesProducts -> productSliderSellingAndSales(
            titleHeader = section.title,
            products = section.products
        )

        is HomeFeedSection.Home1Section -> RowProductList1(section.data)
        is HomeFeedSection.Home2Section -> RowProductList2(section.data)
        is HomeFeedSection.Home3Section -> RowProductList3(section.data)
        is HomeFeedSection.Home4Section -> RowProductList4(section.data)
        is HomeFeedSection.Home5Section -> RowProductList5(section.data)
        is HomeFeedSection.Home6Section -> RowProductList6(section.data)
        is HomeFeedSection.Home7Section -> RowProductList7(section.data)
        is HomeFeedSection.Home8Section -> RowProductList8(section.data)
    }

    if (section.showSpacerAfter) {
        SectionSpacer(showDivider = section.showDividerAfter)
    }
}

@Composable
private fun SectionSpacer(showDivider: Boolean = false) {
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(24.dp)
    )
    if (showDivider) {
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .background(LightGrayColor)
        )
    }
}

@RequiresApi(Build.VERSION_CODES.P)
@Preview(showBackground = true)
@Composable
private fun HomePageLoadingPreview() {
    DigikalaTheme {
        HomePageContent(homeState = HomeScreenState(isLoading = true))
    }
}

@RequiresApi(Build.VERSION_CODES.P)
@Preview(showBackground = true)
@Composable
private fun HomePageErrorPreview() {
    DigikalaTheme {
        HomePageContent(
            homeState = HomeScreenState(error = "خطا در دریافت اطلاعات"),
            onRetry = {}
        )
    }
}
