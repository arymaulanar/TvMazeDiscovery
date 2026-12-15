package com.paopeye.tvmazediscovery.presentation.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.paopeye.tvmazediscovery.R
import com.paopeye.tvmazediscovery.presentation.favorite.FavoriteScreen
import com.paopeye.tvmazediscovery.presentation.home.HomeScreen
import com.paopeye.tvmazediscovery.uikit.widget.dashboardtab.DashboardTab
import com.paopeye.tvmazediscovery.uikit.widget.screenscaffold.ScreenScaffold
import kotlinx.coroutines.launch


@Composable
fun DashboardScreen(
    onNavigateToDetail: (id: String) -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { 2 }
    )
    val scope = rememberCoroutineScope()
    ScreenScaffold(stringResource(R.string.app_name)) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            DashboardTab(
                pagerState = pagerState,
                scope = scope
            )

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->

                when (page) {
                    0 -> HomeScreen(
                        onNavigateToDetail = onNavigateToDetail
                    )

                    1 -> FavoriteScreen(
                        onNavigateToHome = {
                            scope.launch {
                                pagerState.animateScrollToPage(0)
                            }
                        },
                        onNavigateToDetail = onNavigateToDetail
                    )
                }
            }
        }
    }
}
