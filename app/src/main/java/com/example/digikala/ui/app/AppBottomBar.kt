package com.example.digikala.ui.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.digikala.R
import com.example.digikala.ui.theme.MenuItemColor
import com.example.digikala.ui.theme.White
import com.example.digikala.utils.BottomNavigationItem
import com.example.digikala.utils.Const
import com.example.digikala.utils.MyCustomFont

/**
 * Creates and remembers bottom navigation items, avoiding recreation on every recomposition.
 */
@Composable
fun rememberBottomNavItems(): List<BottomNavigationItem> {
    val home = stringResource(R.string.home)
    val categorize = stringResource(R.string.categorize)
    val shoppingCart = stringResource(R.string.shopping_cart)
    val myAccount = stringResource(R.string.my_account)
    val categoryIcon = ImageVector.vectorResource(R.drawable.category_icon)

    return remember(home, categorize, shoppingCart, myAccount, categoryIcon) {
        listOf(
            BottomNavigationItem(home, Icons.Default.Home, Const.HOME),
            BottomNavigationItem(categorize, categoryIcon, Const.CATEGORIES),
            BottomNavigationItem(shoppingCart, Icons.Default.ShoppingCart, Const.SHOPPING_CART),
            BottomNavigationItem(myAccount, Icons.Default.AccountCircle, Const.PROFILE)
        )
    }
}

/**
 * Stateful wrapper for bottom navigation.
 */
@Composable
fun AppBottomBar(
    navController: NavController,
    isVisible: Boolean,
    modifier: Modifier = Modifier
) {
    if (!isVisible) return

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    AppBottomBarContent(
        currentDestination = currentDestination,
        onNavigateToRoute = { route ->
            navController.navigate(route) {
                popUpTo(Const.HOME) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        },
        modifier = modifier
    )
}

/**
 * Pure Stateless BottomBar content:
 * - Independent of NavController & Context
 * - 100% testable and previewable
 */
@Composable
fun AppBottomBarContent(
    currentDestination: NavDestination?,
    onNavigateToRoute: (String) -> Unit,
    modifier: Modifier = Modifier,
    items: List<BottomNavigationItem> = rememberBottomNavItems()
) {
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(Color.DarkGray)
    )
    NavigationBar(
        modifier = modifier.fillMaxWidth(),
        containerColor = White
    ) {
        items.forEach { navigationItem ->
            val isSelected = currentDestination?.hierarchy?.any { it.route == navigationItem.route } == true

            NavigationBarItem(
                selected = isSelected,
                label = {
                    Text(
                        navigationItem.label,
                        fontFamily = MyCustomFont,
                        fontWeight = FontWeight.Normal
                    )
                },
                icon = {
                    Icon(
                        navigationItem.icon,
                        contentDescription = navigationItem.label
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    unselectedIconColor = Color.DarkGray,
                    selectedTextColor = Color.Black,
                    unselectedTextColor = Color.DarkGray,
                    indicatorColor = MenuItemColor
                ),
                onClick = { onNavigateToRoute(navigationItem.route) }
            )
        }
    }
}
