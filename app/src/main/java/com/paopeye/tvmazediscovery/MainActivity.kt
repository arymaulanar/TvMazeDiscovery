package com.paopeye.tvmazediscovery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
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
    NavigationHost(navController = rememberNavController())
    if (!isOnline && !dismissed) {
        ErrorDialog(
            title = "No internet connection",
            message = "Some features may not work until you're back online.",
            icon = Icons.Default.WifiOff,
            onDismiss = { dismissed = true },
        )
    }
}
