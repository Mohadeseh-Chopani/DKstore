package com.example.digikala.ui.app

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.digikala.utils.Const
import com.example.digikala.ui.AccountPage
import com.example.digikala.ui.AttributeInformationPage
import com.example.digikala.ui.CategoriesPage
import com.example.digikala.ui.HomePage
import com.example.digikala.ui.viewModel.HomeViewModel
import com.example.digikala.ui.ProductDetails
import com.example.digikala.ui.SearchPage
import com.example.digikala.ui.ShoppingCartPage
import com.example.digikala.ui.ShowMorePage

/**
 * Main application navigation graph.
 * Separated from Scaffolding UI to adhere to Single Responsibility Principle.
 */
@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun AppNavHost(
    navController: NavHostController,
    homeViewModel: HomeViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Const.HOME,
        modifier = modifier
    ) {
        composable(Const.HOME) { HomePage(homeViewModel) }
        composable(
            "${Const.SHOW_MORE}/{query}",
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) { backStackEntry ->
            val query = backStackEntry.arguments?.getString("query")
            query?.let { ShowMorePage(it) }
        }
        composable(Const.PRODUCT_DETAILS) { ProductDetails() }
        composable(Const.TECHNICAL_INFORMATION) { AttributeInformationPage() }
        composable(Const.CATEGORIES) { CategoriesPage() }
        composable(
            "${Const.SEARCH}/{query}",
            arguments = listOf(navArgument("query") { type = NavType.StringType })
        ) { backStackEntry ->
            val query = backStackEntry.arguments?.getString("query")
            query?.let { SearchPage(it) }
        }
        composable(Const.SHOPPING_CART) { ShoppingCartPage() }
        composable(Const.PROFILE) { AccountPage() }
    }
}
