package com.hybrid.flowtrack.ui.screen.app.setting.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowForwardIos
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hybrid.flowtrack.ui.theme.LocalExtraColors

@Composable
fun SettingsItem(
    title: String,
    subtitle: String? = null,
    icon: ImageVector,
    navigateTo:() -> Unit,
    trailing: @Composable () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(LocalExtraColors.current.settingItemBg)
            .padding(vertical = 10.dp)
            .clickable(onClick = { navigateTo() }),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box (modifier = Modifier.padding(horizontal = 10.dp)){
            Icon(icon, contentDescription = title, tint = LocalExtraColors.current.settingItemIcon)
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontWeight = FontWeight.Bold, color = LocalExtraColors.current.settingItemTitle)
            subtitle?.let {
                Spacer(modifier = Modifier.padding(3.dp))
                Text(it, style = MaterialTheme.typography.bodySmall, color = LocalExtraColors.current.settingItemSubTitle)
            }
        }

        Box(modifier = Modifier.padding(horizontal = 10.dp)) {
            if( trailing == {} )
                Icon(imageVector = Icons.Outlined.ArrowForwardIos, contentDescription = title)
            else
                trailing()
        }
    }
}