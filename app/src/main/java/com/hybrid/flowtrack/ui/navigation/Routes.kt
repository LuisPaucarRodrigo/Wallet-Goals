package com.hybrid.flowtrack.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Routes: NavKey {
    @Serializable data object Auth: Routes(){
        @Serializable data object Login:Routes()
        @Serializable data object Register:Routes()
    }

    @Serializable data object App:Routes() {
        @Serializable data object Wallet : Routes(){
            @Serializable data object Wallet : Routes()
            @Serializable data object History: Routes()
            @Serializable data object TransactionForm: Routes()
        }
        @Serializable data object Goal : Routes(){
            @Serializable data object Goal : Routes()
            @Serializable data class GoalDetail(val goalId:Long) : Routes()
            @Serializable data class GoalForm(val goalId:Long?): Routes()
            @Serializable data class History(val goalId:Long):Routes()
            @Serializable data class TransactionForm(val goalId:Long):Routes()
        }
        @Serializable data object Setting:Routes(){
            @Serializable data object Settings:Routes()
            @Serializable data object Profile:Routes()
            @Serializable data object Personalization:Routes()
            @Serializable data object Security: Routes()
            @Serializable data object ChangePassword: Routes()
            @Serializable data object Themes:Routes()
        }
    }
}