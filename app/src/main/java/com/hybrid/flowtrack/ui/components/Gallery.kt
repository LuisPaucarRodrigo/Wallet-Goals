package com.hybrid.flowtrack.ui.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

@Composable
fun Gallery(
    wantToShow: Boolean,
    onImageCanceled:() -> Unit,
    onImageSelected: (Uri) -> Unit
) {
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            onImageSelected(uri)
        } else {
            onImageCanceled()
        }

    }

    LaunchedEffect(wantToShow) {
        if (wantToShow) launcher.launch("image/*")
    }
}