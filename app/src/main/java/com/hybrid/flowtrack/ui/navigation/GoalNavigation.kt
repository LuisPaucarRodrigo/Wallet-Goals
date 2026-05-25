package com.hybrid.flowtrack.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.hybrid.flowtrack.ui.screen.app.goal.detail.GoalDetailScreen
import com.hybrid.flowtrack.ui.screen.app.goal.form.GoalFormScreen
import com.hybrid.flowtrack.ui.screen.app.goal.index.GoalScreen
import com.hybrid.flowtrack.ui.screen.app.history.HistoryScreen
import com.hybrid.flowtrack.ui.screen.app.transactionForm.TransactionFormScreen

@Composable
fun GoalNavigation() {
    val backStack = rememberNavBackStack(Routes.App.Goal.Goal)
    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Routes.App.Goal.Goal> {
                GoalScreen(
                    goToGoalFormScreen = { backStack.add(Routes.App.Goal.GoalForm(it)) },
                    goToDetailScreen = { backStack.add(Routes.App.Goal.GoalDetail(it)) },
                    goToTransactionFormScreen = { goalId ->
                        backStack.add(
                            Routes.App.Goal.TransactionForm(
                                goalId = requireNotNull(goalId)
                            )
                        )
                    }
                )
            }
            entry<Routes.App.Goal.GoalForm> {
                GoalFormScreen(
                    goalId = it.goalId,
                    backToGoalScreen = { backStack.removeLastOrNull() }
                )
            }
            entry<Routes.App.Goal.GoalDetail> {
                GoalDetailScreen(
                    goalId = it.goalId,
                    goToHistoryScreen = { backStack.add(Routes.App.Goal.History(it)) }
                )
            }
            entry<Routes.App.Goal.History> {
                HistoryScreen(
                    goalId = it.goalId
                )
            }
            entry<Routes.App.Goal.TransactionForm> {
                TransactionFormScreen(
                    goalId = it.goalId,
                    backToWallet = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}