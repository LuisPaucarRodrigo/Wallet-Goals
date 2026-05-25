package com.hybrid.flowtrack.ui.navigation.root

sealed class RootState {
    data object Loading: RootState()
    data object Unauthenticated : RootState()
    data object Authenticated : RootState()
}