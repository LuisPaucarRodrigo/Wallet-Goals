package com.hybrid.flowtrack.ui.navigation.wallet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.hybrid.flowtrack.ui.navigation.Routes
import com.hybrid.flowtrack.ui.theme.LocalExtraColors

@Composable
fun MainContainer(
    title: WalletOption,
    listItem: List<WalletItem>,
    goToScreen: (Routes) -> Unit,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LocalExtraColors.current.appBg)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 85.dp)
        ) {
            content()
        }

        FloatingMenu(
            title = title,
            listItem = listItem,
            navigate = { route ->
                goToScreen(route)
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun FloatingMenu(
    title: WalletOption,
    listItem: List<WalletItem>,
    modifier: Modifier,
    navigate: (Routes) -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .padding(bottom = 10.dp)
            .clip(shape = RoundedCornerShape(16.dp))
            .background(LocalExtraColors.current.floatMenuBg),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        listItem.forEach {
            Column(
                modifier = Modifier
                    .padding(10.dp)
                    .clickable(
                        onClick = {
                            navigate(it.route)
                        }
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = if (it.title == title) it.iconSelected else it.icon,
                    contentDescription = stringResource(it.title.value),
                    tint = if (it.title == title) LocalExtraColors.current.appMenuSelected else LocalExtraColors.current.appMenuUnSelected
                )
                Text(
                    text = stringResource(it.title.value),
                    color = if (it.title == title) LocalExtraColors.current.appMenuSelected else LocalExtraColors.current.appMenuUnSelected
                )
            }
        }
    }
}