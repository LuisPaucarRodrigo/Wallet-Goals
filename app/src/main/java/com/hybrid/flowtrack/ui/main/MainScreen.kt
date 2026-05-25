package com.hybrid.flowtrack.ui.main

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.ui.navigation.root.RootNavigation
import com.hybrid.flowtrack.ui.theme.FlowTrackTheme

@Composable
fun MainScreen(
    changeSplashScreen: () -> Unit,
    mainVm: MainVm = hiltViewModel<MainVm>()
) {
    val state by mainVm.uiState.collectAsState()

    FlowTrackTheme(
        darkTheme = state.theme
    ) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize(),
        ) { innerPadding ->
            RootNavigation(
                changeSplashScreen = { changeSplashScreen() },
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
