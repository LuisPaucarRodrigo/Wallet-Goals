package com.hybrid.flowtrack.ui.screen.app.setting.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.components.ErrorNotify
import com.hybrid.flowtrack.ui.theme.LocalExtraColors

@Composable
fun SettingsTemplate(
    title: String? = null,
    error: Error = Error(),
    description: String? = null,
    content: @Composable () -> Unit
) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LocalExtraColors.current.settingBg)
                .padding(horizontal = 16.dp)
        ) {
            Column {
                title?.let {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = LocalExtraColors.current.settingTitle
                    )
                }
                description?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = LocalExtraColors.current.settingSubTitle
                    )
                }
            }
            Spacer(modifier = Modifier.padding(vertical = 5.dp))
            content()
        }
        ErrorNotify(error)
    }
}