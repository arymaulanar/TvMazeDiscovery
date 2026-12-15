package com.paopeye.tvmazediscovery

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.util.Consumer
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import com.paopeye.tvmazediscovery.presentation.base.LocalNetworkState
import com.paopeye.tvmazediscovery.presentation.base.NetworkUiState
import com.paopeye.tvmazediscovery.presentation.navigation.NavigationHost
import com.paopeye.tvmazediscovery.uikit.theme.TvMazeDiscoveryTheme
import com.paopeye.tvmazediscovery.uikit.widget.errordialog.ErrorDialog
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TvMazeDiscoveryTheme {
                AppRoot()
            }
        }
    }
}

@Composable
fun AppRoot(viewModel: MainViewModel = hiltViewModel()) {
    val isOnline by viewModel.isOnline.collectAsStateWithLifecycle()
    var dismissed by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(isOnline) { if (isOnline) dismissed = false }
    val networkState = NetworkUiState(
        isOnline = isOnline,
        offlineDialogDismissed = dismissed,
    )
    val navController = rememberNavController()
    val activity = LocalContext.current as? ComponentActivity
    DisposableEffect(activity, navController) {
        val listener = Consumer<Intent> { intent ->
            navController.handleDeepLink(intent)
        }
        activity?.addOnNewIntentListener(listener)
        onDispose {
            activity?.removeOnNewIntentListener(listener)
        }
    }
    CompositionLocalProvider(LocalNetworkState provides networkState) {
        NavigationHost(navController = navController)
    }
    if (!isOnline && !dismissed) {
        ErrorDialog(
            title = stringResource(R.string.error_no_internet_title),
            message = stringResource(R.string.error_no_internet_message),
            icon = Icons.Default.WifiOff,
            onDismiss = { dismissed = true },
        )
    }
}
