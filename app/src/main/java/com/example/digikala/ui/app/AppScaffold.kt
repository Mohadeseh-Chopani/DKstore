package com.example.digikala.ui.app

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.digikala.ui.theme.White
import com.example.digikala.ui.viewModel.HomeViewModel
import com.example.digikala.ui.viewModel.MainViewModel
import com.example.digikala.utils.LocalProvider

/**
 * Stateful AppScaffold composable.
 * - Bridges Navigation, MainViewModel and AppScaffoldContent.
 * - Handles synchronization of backstack route to MainViewModel.
 */
@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun AppScaffold(
    modifier: Modifier = Modifier,
    homeViewModel: HomeViewModel,
    mainViewModel: MainViewModel = viewModel(),
    navController: NavHostController = LocalProvider.LocalNavController.current
) {
    val uiState by mainViewModel.uiState.collectAsState()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    LaunchedEffect(currentRoute) {
        mainViewModel.onRouteChanged(currentRoute)
    }

    AppScaffoldContent(
        modifier = modifier,
        topBar = {
            AppTopBar(
                topBarState = uiState.topBarState,
                onBackClick = { navController.popBackStack() }
            )
        },
        bottomBar = {
            AppBottomBar(
                navController = navController,
                isVisible = uiState.isBottomBarVisible
            )
        }
    ) { innerPadding ->
        AppNavHost(
            navController = navController,
            homeViewModel = homeViewModel,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

/**
 * Pure Stateless App Scaffold.
 * - 100% testable and usable in Compose Previews.
 */
@Composable
fun AppScaffoldContent(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Scaffold(
            modifier = modifier
                .fillMaxSize()
                .background(White)
                .padding(top = 14.dp),
            topBar = topBar,
            bottomBar = bottomBar,
            containerColor = White
        ) { innerPadding ->
            content(innerPadding)
        }
    }
}

/**
 * Backward compatibility alias for BaseStructure
 */
@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun BaseStructure(
    modifier: Modifier = Modifier,
    homeViewModel: HomeViewModel,
    mainViewModel: MainViewModel = viewModel(),
    navController: NavHostController = LocalProvider.LocalNavController.current
) {
    AppScaffold(
        modifier = modifier,
        homeViewModel = homeViewModel,
        mainViewModel = mainViewModel,
        navController = navController
    )
}
