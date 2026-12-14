package com.paopeye.tvmazediscovery.uikit.widget.errordialog

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.runtime.Composable

@Composable
fun NoInternetDialog(
    onDismiss: () -> Unit,
    onRetry: () -> Unit,
) {
    ErrorDialog(
        title = "No internet connection",
        message = "Please check your connection and try again.",
        icon = Icons.Default.WifiOff,
        confirmText = "Retry",
        onConfirm = onRetry,
        dismissText = "Dismiss",
        onDismiss = onDismiss,
    )
}