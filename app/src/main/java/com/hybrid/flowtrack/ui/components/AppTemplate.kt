package com.hybrid.flowtrack.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hybrid.flowtrack.ui.theme.LocalExtraColors

@Composable
fun AppTemplate(
    error: Error = Error(),
    title: String? = null,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LocalExtraColors.current.appBg)
                .padding(horizontal = 16.dp)
        ) {
            title?.let {
                Spacer(modifier = Modifier.padding(vertical = 5.dp))
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = LocalExtraColors.current.settingTitle
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 5.dp))
            content()
        }
        ErrorNotify(error)
    }
}