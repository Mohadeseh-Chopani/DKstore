package com.example.digikala.utils

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController
import com.example.digikala.ui.viewModel.CategoriesViewModel
import com.example.digikala.ui.viewModel.ProductViewModel
import com.example.digikala.ui.viewModel.ProfileViewModel
import com.example.digikala.ui.viewModel.SearchViewModel
import com.example.digikala.ui.viewModel.ShoppingCardViewModel

object LocalProvider {
    val LocalProductViewModel = staticCompositionLocalOf<ProductViewModel> {
        error("ProductViewModel not provided")
    }
    val LocalNavController = staticCompositionLocalOf<NavHostController> {
        error("NavController not provided")
    }

    val LocalCategoriesViewModel = staticCompositionLocalOf<CategoriesViewModel> {
        error("CategoriesViewModel not provided")
    }

    val LocalSearchViewModel = staticCompositionLocalOf<SearchViewModel> {
        error("SearchViewModel not provided")
    }

    val LocalShoppingCardViewModel = staticCompositionLocalOf<ShoppingCardViewModel> {
        error("ShoppingCardViewModel not provided")
    }

    val LocalProfileViewModel = staticCompositionLocalOf<ProfileViewModel> {
        error("ProfileViewModel not provided")
    }
}