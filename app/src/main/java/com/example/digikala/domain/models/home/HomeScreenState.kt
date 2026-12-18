package com.example.digikala.domain.models.home

import androidx.compose.runtime.Immutable

@Immutable
data class HomeScreenState(
    val sections: List<HomeFeedSection> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedCategoryIndex: Int = 0
)
