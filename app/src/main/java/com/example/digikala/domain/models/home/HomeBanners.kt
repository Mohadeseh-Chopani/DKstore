package com.example.digikala.domain.models.home

import androidx.compose.runtime.Immutable

@Immutable
data class HomeBanners(
    val topSliderBanners: List<MainBanner> = emptyList(),
    val promoGridUrls: List<String> = emptyList(),
    val midSlider1: List<MainBanner> = emptyList(),
    val midSlider2: List<MainBanner> = emptyList(),
    val midSlider3: List<MainBanner> = emptyList()
)
