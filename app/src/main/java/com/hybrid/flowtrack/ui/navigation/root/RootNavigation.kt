package com.hybrid.flowtrack.ui.navigation.root

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hybrid.flowtrack.ui.navigation.app.AppNavigation
import com.hybrid.flowtrack.ui.navigation.AuthNavigation

@Composable
fun RootNavigation(
    modifier: Modifier,
    changeSplashScreen: () -> Unit,
    roomVM: RootVM = hiltViewModel<RootVM>()
) {
    val rootState by roomVM.uiState.collectAsStateWithLifecycle()

    Column(modifier = modifier) {
        when (rootState) {
            RootState.Authenticated -> {
                changeSplashScreen()
                AppNavigation()
            }

            RootState.Unauthenticated -> {
                changeSplashScreen()
                AuthNavigation()
            }

            RootState.Loading -> Unit
        }
    }
}