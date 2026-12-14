package com.paopeye.tvmazediscovery.presentation.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.paopeye.tvmazediscovery.presentation.favorite.FavoriteScreen
import com.paopeye.tvmazediscovery.presentation.home.HomeScreen
import com.paopeye.tvmazediscovery.uikit.widget.dashboardtab.DashboardTab
import com.paopeye.tvmazediscovery.uikit.widget.screenscaffold.ScreenScaffold


@Composable
fun DashboardScreen(
    navController: NavController
) {
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { 2 }
    )
    ScreenScaffold("TvMaze") {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            DashboardTab(
                pagerState = pagerState
            )

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->

                when (page) {
                    0 -> HomeScreen()
                    1 -> FavoriteScreen()
                }
            }
        }
    }
}
