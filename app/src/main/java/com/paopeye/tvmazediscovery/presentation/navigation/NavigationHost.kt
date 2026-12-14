package com.paopeye.tvmazediscovery.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.paopeye.tvmazediscovery.presentation.dashboard.DashboardScreen


@Composable
fun NavigationHost(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Dashboard
    ) {
        composable<Dashboard> {
            DashboardScreen(navController)
        }
        composable<Detail> { backStackEntry ->
            val route = backStackEntry.toRoute<Detail>()
//            DiscoverScreen(
//                navController,
//                route.genreId,
//                route.genreName
//            )
        }
    }
}