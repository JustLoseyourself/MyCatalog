package com.justloseyourself.mycatalog.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.justloseyourself.mycatalog.feature.catalog.CatalogScreen
import com.justloseyourself.mycatalog.feature.detail.BookDetailScreen

@Composable
fun CatalogNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Route.Catalog,
        modifier = modifier
    ) {
        composable<Route.Catalog> {
            CatalogScreen(
                onBookClick = { bookId ->
                    navController.navigate(Route.Detail(bookId))
                }
            )
        }

        composable<Route.Detail> {
            BookDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
