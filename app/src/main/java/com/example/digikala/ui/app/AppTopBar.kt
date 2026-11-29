package com.example.digikala.ui.app

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.digikala.ui.searchBox
import com.example.digikala.ui.searchBoxInSearchPage

/**
 * TopBar component for the main application scaffold.
 * Stateless and driven by TopBarState.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    topBarState: TopBarState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    homeSearchContent: @Composable () -> Unit = { searchBox() },
    searchPageContent: @Composable () -> Unit = { searchBoxInSearchPage() }
) {
    when (topBarState) {
        is TopBarState.Hidden -> {
            // Nothing rendered
        }

        is TopBarState.HomeSearch -> {
            Column(modifier = modifier) {
                Spacer(modifier = Modifier.height(40.dp))
                homeSearchContent()
            }
        }

        is TopBarState.SearchPageBar -> {
            Column(modifier = modifier) {
                Spacer(modifier = Modifier.height(40.dp))
                searchPageContent()
            }
        }

        is TopBarState.TitleWithClose -> {
            TopAppBar(
                modifier = modifier,
                title = { Text(topBarState.title) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.Close, contentDescription = "Close Icon")
                    }
                }
            )
        }

        is TopBarState.TitleWithBack -> {
            TopAppBar(
                modifier = modifier,
                title = { Text(topBarState.title) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowForward, contentDescription = "Back Icon")
                    }
                }
            )
        }
    }
}
