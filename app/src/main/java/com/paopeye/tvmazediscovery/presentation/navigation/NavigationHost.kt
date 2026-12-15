package com.paopeye.tvmazediscovery.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import com.paopeye.tvmazediscovery.presentation.dashboard.DashboardScreen
import com.paopeye.tvmazediscovery.presentation.detail.MovieDetailScreen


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
            DashboardScreen(onNavigateToDetail = { navController.navigate(Detail(it)) })
        }
        composable<Detail>(
            deepLinks = listOf(navDeepLink<Detail>(basePath = "movieapp://detail"))
        ) { _ ->
            MovieDetailScreen(
                onClickBackButton = { navController.popBackStack() }
            )
        }
    }
}