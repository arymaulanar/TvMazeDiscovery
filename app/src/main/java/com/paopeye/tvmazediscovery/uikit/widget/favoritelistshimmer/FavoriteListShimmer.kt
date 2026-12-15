package com.paopeye.tvmazediscovery.uikit.widget.favoritelistshimmer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.paopeye.tvmazediscovery.uikit.animation.rememberShimmerBrush
import com.paopeye.tvmazediscovery.uikit.widget.shimmerbox.ShimmerBox

@Composable
fun FavoriteListShimmer() {
    val brush = rememberShimmerBrush()
    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "fav_text_shimmer") {
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .fillMaxWidth(0.65f)
                    .height(24.dp)
            )
        }

        item(key = "fav_card_shimmer") {
            ShimmerBox(
                brush = brush,
                modifier = Modifier
                    .fillMaxWidth(0.65f)
                    .height(40.dp)
            )
        }
    }
}