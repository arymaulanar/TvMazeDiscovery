package com.paopeye.tvmazediscovery.uikit.widget.apptopbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp


@Composable
fun AppTopBar(
    title: String,
    leftContent: @Composable (() -> Unit)? = null,
    rightContent: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.width(48.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            leftContent?.invoke()
        }

        Text(
            text = title,
            modifier = Modifier.weight(1f),
//            style = AppTextStyle.Heading3,
            textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier.widthIn(min = 48.dp),
            horizontalArrangement = Arrangement.End,
            content = rightContent
        )
    }
}
