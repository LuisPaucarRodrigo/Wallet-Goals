package com.hybrid.flowtrack.ui.navigation.app

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.core.util.getGreeting
import com.hybrid.flowtrack.ui.navigation.GoalNavigation
import com.hybrid.flowtrack.ui.navigation.MainItem
import com.hybrid.flowtrack.ui.navigation.MainOption
import com.hybrid.flowtrack.ui.navigation.SettingNavigation
import com.hybrid.flowtrack.ui.navigation.toMenuItem
import com.hybrid.flowtrack.ui.navigation.wallet.WalletNavigation
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun AppNavigation(
    appNavigationVM: AppNavigationVM = hiltViewModel<AppNavigationVM>()
) {
    val profile by appNavigationVM.uiState.collectAsState()
    var drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val listItem = MainOption.entries.map { it.toMenuItem() }
    var selected by remember { mutableStateOf(MainOption.HOME) }
    val scope = rememberCoroutineScope()
    ModalNavigationDrawer(
        modifier = Modifier.background(LocalExtraColors.current.appBg),
        drawerContent = {
            AppDrawerContent(
                profile = profile,
                selected = selected,
                listItem = listItem,
                navigate = {
                    selected = it
                    scope.launch { drawerState.close() }
                }
            )
        },
        drawerState = drawerState
    ) {
        Column {
            DrawerHead(
                mainOption = selected,
                drawerState = drawerState,
                scope = scope
            )
            when (selected) {
                MainOption.HOME -> WalletNavigation()
                MainOption.GOAL -> GoalNavigation()
                MainOption.SETTING -> SettingNavigation()
            }
        }
    }
}

@Composable
fun DrawerHead(
    mainOption: MainOption,
    drawerState: DrawerState,
    scope: CoroutineScope
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = {
            scope.launch {
                if (drawerState.isClosed) {
                    drawerState.open()
                } else {
                    drawerState.close()
                }
            }
        }) {
            Icon(Icons.Outlined.Menu, contentDescription = "Menu")
        }
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = stringResource(mainOption.value),
            color = LocalExtraColors.current.appTitle,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ProfileHead(profile: ProfileUiState) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(start = 15.dp)
    ) {
        Image(
            modifier = Modifier.size(40.dp),
            painter = painterResource(R.drawable.logo_drawable),
            contentDescription = "AppLogo"
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(verticalArrangement = Arrangement.Center) {
            Text(
                text = stringResource(getGreeting()),
                color = LocalExtraColors.current.appText
            )

            profile.fullName?.let {
                Text(
                    text = it,
                    color = LocalExtraColors.current.appTitle
                )
            }
        }
    }
}

@Composable
fun AppDrawerContent(
    profile: ProfileUiState,
    selected: MainOption,
    listItem: List<MainItem>,
    navigate: (MainOption) -> Unit,
) {
    ModalDrawerSheet {
        ProfileHead(
            profile = profile
        )

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 10.dp),
        )
        Column {
            listItem.forEach {
                NavigationDrawerItem(
                    label = { Text(stringResource(it.title.value)) },
                    selected = selected == it.title,
                    icon = { Icon(it.icon, contentDescription = null) },
                    onClick = { navigate(it.title) }
                )
            }
        }
    }
}

