package com.hybrid.flowtrack.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.hybrid.flowtrack.domain.app.setting.entities.Theme


data class AppColors(
    val appBg: Color,

    val settingBg: Color,
    val settingTitle: Color,
    val settingSubTitle: Color,
    val settingText: Color,
    val settingItemBg: Color,
    val settingItemTitle: Color,
    val settingItemIcon: Color,
    val settingItemSubTitle: Color,

    val settingFormBg: Color,
    val settingFormLabel: Color,
    val settingFormText: Color,
    val settingFormIconBg: Color,
    val settingFormIcon: Color,
    val settingFormDisabled: Color,
    val settingFormEnabled: Color,
    val settingFormButton: Color,

    val walletCardBg: Color,
    val walletCardText: Color,

    val floatMenuBg: Color,
    val transactionTypeText: Color,

    val appMenuSelected: Color,
    val appMenuUnSelected: Color,

    val appTitle: Color,
    val appText: Color,

    val appCardTitle: Color,
    val appCardText: Color,
    val appCardSubText: Color,
    val appCardBg: Color,
    val appCardBorder: Color,
    val appCardProgress: Color,

    val appAddButtonBorder: Color,
    val appAddButtonContent: Color,
    val appAddButtonText: Color,

    val appFormBg: Color,
    val appFormLabel: Color,
    val appFormText: Color,
    val appFormIconBg: Color,
    val appFormIcon: Color,
    val appFormDisabled: Color,
    val appFormEnabled: Color,
    val appFormButton: Color,
)

val LightCustomColors = AppColors(
    appBg = Color.White,
    settingBg = Color(0x59EFEEEE),
    settingTitle = Color.Black,
    settingSubTitle = Color(0xFF9E9E9E),
    settingText = Color.Black,
    settingItemBg = Color.White,
    settingItemTitle = Color.Black,
    settingItemIcon = Color(0xFF4B88D2),
    settingItemSubTitle = Color(0xFF9E9E9E),

    settingFormBg = Color.White,
    settingFormLabel = Color.Black,
    settingFormText = Color.Black,
    settingFormIconBg = Color(0xFF9E9E9E),
    settingFormIcon = Color(0xFF4B88D2),
    settingFormEnabled = Color(0xFF4B88D2),
    settingFormDisabled = Color(0xFF9E9E9E),
    settingFormButton = Color.White,

    walletCardBg = Color(0xFF0F5054),
    walletCardText = Color(0xFFCBF0F0),

    floatMenuBg = Color(0xFFF4F6F7),
    transactionTypeText = Color(0xFF3C8F73),

    appMenuSelected = Color(0xFF205E56),
    appMenuUnSelected = Color(0xFF9E9E9E),

    appTitle = Color.Black,
    appText = Color(0xFF9E9E9E),
    appCardTitle = Color.Black,
    appCardText = Color.Black,
    appCardSubText = Color(0xFFB0B2B5),
    appCardBg = Color(0xFFF4F6F7),
    appCardBorder = Color(0xFF605E5E),
    appCardProgress = Color(0xFF205E56),

    appAddButtonBorder = Color(0xFF205E56),
    appAddButtonContent = Color.White,
    appAddButtonText = Color(0xFF205E56),

    appFormBg = Color.White,
    appFormLabel = Color.Black,
    appFormText = Color.Black,
    appFormIconBg = Color(0xFF9E9E9E),
    appFormIcon = Color(0xFF4B88D2),
    appFormEnabled = Color(0xFF205E56),
    appFormDisabled = Color(0xFF9E9E9E),
    appFormButton = Color.White,
)

val DarkCustomColors = AppColors(
    appBg = Color(0xFF1F1D1D),
    settingBg = Color(0xFF1F1D1D),
    settingTitle = Color.White,
    settingSubTitle = Color(0xFF9E9E9E),
    settingText = Color.White,
    settingItemBg = Color(0xFF2E2E2F),
    settingItemTitle = Color.White,
    settingItemIcon = Color(0xFF4B88D2),
    settingItemSubTitle = Color(0xFF9E9E9E),

    settingFormBg = Color(0xFF2E2E2F),
    settingFormLabel = Color.White,
    settingFormText = Color.White,
    settingFormIconBg = Color(0xFF9E9E9E),
    settingFormIcon = Color(0xFF4B88D2),
    settingFormEnabled = Color(0xFF4B88D2),
    settingFormDisabled = Color(0xFF9E9E9E),
    settingFormButton = Color.White,

    walletCardBg = Color(0xFF0F5054),
    walletCardText = Color(0xFFCBF0F0),

    floatMenuBg = Color(0xFF2E2E2F),
    transactionTypeText = Color(0xFF3C8F73),

    appMenuSelected = Color(0xFF205E56),
    appMenuUnSelected = Color(0xFF9E9E9E),

    appTitle = Color.White,
    appText = Color(0xFF9E9E9E),
    appCardTitle = Color.White,
    appCardText = Color.White,
    appCardSubText = Color(0xFF9E9E9E),
    appCardBg = Color(0xFF2E2E2F),
    appCardBorder = Color(0xFF605E5E),
    appCardProgress = Color(0xFF205E56),

    appAddButtonBorder = Color(0xFF205E56),
    appAddButtonContent = Color.White,
    appAddButtonText = Color(0xFF205E56),

    appFormBg = Color(0xFF2E2E2F),
    appFormLabel = Color.White,
    appFormText = Color.White,
    appFormIconBg = Color(0xFF9E9E9E),
    appFormIcon = Color(0xFF4B88D2),
    appFormEnabled = Color(0xFF205E56),
    appFormDisabled = Color(0xFF9E9E9E),
    appFormButton = Color.White,
)

val LocalExtraColors = staticCompositionLocalOf {
    LightCustomColors
    DarkCustomColors
}

@Composable
fun FlowTrackTheme(
    darkTheme: Theme,
    content: @Composable () -> Unit
) {
    val extraColors = when (darkTheme) {
        Theme.DEFAULT -> {
            if (isSystemInDarkTheme()) DarkCustomColors else LightCustomColors
        }

        Theme.LIGHT -> LightCustomColors
        Theme.DARK -> DarkCustomColors
    }
    val colorScheme = when (darkTheme) {
        Theme.DEFAULT -> {
            if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()
        }

        Theme.LIGHT -> lightColorScheme()
        Theme.DARK -> darkColorScheme()
    }

    CompositionLocalProvider(
        LocalExtraColors provides extraColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}