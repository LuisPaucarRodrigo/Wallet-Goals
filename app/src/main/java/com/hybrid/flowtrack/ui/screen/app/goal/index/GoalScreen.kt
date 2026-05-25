package com.hybrid.flowtrack.ui.screen.app.goal.index

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.hybrid.flowtrack.R
import com.hybrid.flowtrack.ui.components.AppTemplate
import com.hybrid.flowtrack.ui.components.Error
import com.hybrid.flowtrack.ui.components.lists.LazyColumnTemplate
import com.hybrid.flowtrack.ui.screen.app.goal.form.toDropdownOptions
import com.hybrid.flowtrack.ui.theme.LocalExtraColors
import kotlinx.coroutines.delay

@Composable
fun GoalScreen(
    goToGoalFormScreen: (Long?) -> Unit,
    goToDetailScreen: (Long) -> Unit,
    goToTransactionFormScreen: (Long) -> Unit,
    goalVM: GoalVM = hiltViewModel<GoalVM>()
) {
    val goal by goalVM.uiState.collectAsState()
    var error by remember { mutableStateOf(Error()) }
    val listOptions = GoalAction.entries
    var goalActionPrompts by remember { mutableStateOf(GoalActionPrompts()) }

    LaunchedEffect(Unit) {
        goalVM.event.collect { event ->
            when (event) {
                is GoalEvent.ShowError -> {
                    error = Error(showError = true, errorMessage = event.errorMessage)
                    delay(3000)
                    error = Error()
                }
            }
        }
    }
    AppTemplate(
        error = error,
    ) {
        Box {
            Column(modifier = Modifier.fillMaxWidth()) {
                GoalAddButton(goToGoalFormScreen = { goToGoalFormScreen(null) })
                Spacer(modifier = Modifier.height(10.dp))
                LazyColumnTemplate(
                    itemList = goal.goalList,
                    isLoading = goal.isLoading,
                    itemContent = {
                        GoalItem(
                            item = it,
                            goalActionPrompts = {
                                goalActionPrompts = GoalActionPrompts(showBottomSheet = true, goalId = it.goal.id)
                            },
                            goToTransactionFormScreen = { goToTransactionFormScreen(it.goal.id) }
                        )
                    }
                )
            }
            GoalBottomSheet(
                options = listOptions,
                goalActionPrompts = goalActionPrompts,
                eventGoalAction = {
                    when (it) {
                        GoalAction.DETAILS -> {
                            goToDetailScreen(goalActionPrompts.goalId)
                        }

                        GoalAction.EDIT -> {
                            goToGoalFormScreen(goalActionPrompts.goalId)
                        }

                        GoalAction.DELETE -> {
                            goalVM.onDelete(goalActionPrompts.goalId)
                        }
                    }
                    goalActionPrompts = GoalActionPrompts()
                },
                dismissShowBottomSheet = {
                    goalActionPrompts = GoalActionPrompts()
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoalBottomSheet(
    options: List<GoalAction>,
    goalActionPrompts: GoalActionPrompts,
    eventGoalAction: (GoalAction) -> Unit,
    dismissShowBottomSheet: () -> Unit
) {
    if (goalActionPrompts.showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                dismissShowBottomSheet()
            }
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
            ) {
                options.forEach {
                    Button(
                        onClick = { eventGoalAction(it) },
                        modifier = Modifier.fillMaxWidth().padding(top = 5.dp),
                        shape = RoundedCornerShape(13.dp),
                        colors = ButtonColors(
                            containerColor = LocalExtraColors.current.walletCardBg,
                            contentColor = LocalExtraColors.current.walletCardBg,
                            disabledContainerColor = LocalExtraColors.current.walletCardBg,
                            disabledContentColor = LocalExtraColors.current.walletCardBg
                        ),
                    ) {
                        Text(
                            text = stringResource(it.value),
                            color = LocalExtraColors.current.settingFormButton,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(5.dp)
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun GoalAddButton(
    goToGoalFormScreen: () -> Unit
) {
    Button(
        onClick = { goToGoalFormScreen() },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        border = BorderStroke(2.dp, LocalExtraColors.current.appAddButtonText),
        colors = ButtonColors(
            containerColor = LocalExtraColors.current.appAddButtonContent,
            contentColor = LocalExtraColors.current.appAddButtonContent,
            disabledContainerColor = LocalExtraColors.current.appAddButtonContent,
            disabledContentColor = LocalExtraColors.current.appAddButtonContent
        ),
        shape = RoundedCornerShape(50.dp)
    ) {
        Text(
            text = stringResource(R.string.add_goal),
            color = LocalExtraColors.current.appAddButtonText
        )
        Spacer(modifier = Modifier.width(5.dp))
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = stringResource(R.string.add_goal),
            tint = LocalExtraColors.current.appAddButtonText
        )
    }
}

@Composable
fun GoalItem(
    item: GoalSummaryUi,
    goalActionPrompts: () -> Unit,
    goToTransactionFormScreen: () -> Unit
) {
    val progress = (item.balance.toFloat() / item.goal.target.toFloat()).coerceIn(0f, 1f)
    val percentage = progress * 100
    val category = item.goal.category.toDropdownOptions()
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(10))
            .clickable(onClick = { goalActionPrompts() })
            .background(LocalExtraColors.current.appCardBg)
            .padding(15.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            category.iconDrawable?.let {
                Image(
                    modifier = Modifier
                        .size(35.dp),
                    painter = painterResource(it),
                    contentDescription = item.goal.category.value
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        modifier = Modifier.padding(bottom = 3.dp),
                        text = item.goal.title,
                        color = LocalExtraColors.current.appCardText,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                modifier = Modifier.padding(bottom = 3.dp),
                text = stringResource(R.string.progress),
                color = LocalExtraColors.current.appCardText
            )
            Text(
                modifier = Modifier.padding(bottom = 3.dp),
                text = "${percentage}%",
                color = LocalExtraColors.current.appCardText
            )
        }
        Spacer(modifier = Modifier.height(3.dp))
        LinearProgressIndicator(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp),
            progress = { progress },
            color = LocalExtraColors.current.appCardProgress,
            trackColor = Color.LightGray
        )
        Spacer(modifier = Modifier.height(3.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                modifier = Modifier.padding(bottom = 3.dp),
                text = "S/ ${item.balance}",
                color = LocalExtraColors.current.appCardText
            )
            Text(
                modifier = Modifier.padding(bottom = 3.dp),
                text = "S/ ${item.goal.target}",
                color = LocalExtraColors.current.appCardText
            )
        }
        Button(
            onClick = { goToTransactionFormScreen() },
            shape = RoundedCornerShape(13.dp),
            colors = ButtonColors(
                containerColor = LocalExtraColors.current.walletCardBg,
                contentColor = LocalExtraColors.current.walletCardBg,
                disabledContainerColor = LocalExtraColors.current.walletCardBg,
                disabledContentColor = LocalExtraColors.current.walletCardBg
            ),
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.add),
                color = LocalExtraColors.current.settingFormButton,
                fontSize = 16.sp,
                modifier = Modifier.padding(5.dp)
            )
        }
    }
}