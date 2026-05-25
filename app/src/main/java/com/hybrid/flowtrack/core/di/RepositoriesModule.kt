package com.hybrid.flowtrack.core.di

import com.hybrid.flowtrack.data.auth.AuthRepositoryImpl
import com.hybrid.flowtrack.data.goal.GoalRepositoryImpl
import com.hybrid.flowtrack.data.session.SessionRepositoryImpl
import com.hybrid.flowtrack.data.setting.SettingsRepositoryImpl
import com.hybrid.flowtrack.data.setting.profile.ProfileRepositoryImpl
import com.hybrid.flowtrack.data.transaction.TransactionRepositoryImpl
import com.hybrid.flowtrack.domain.app.goal.repository.GoalRepository
import com.hybrid.flowtrack.domain.app.setting.repositories.ProfileRepository
import com.hybrid.flowtrack.domain.auth.repositories.AuthRepository
import com.hybrid.flowtrack.domain.session.repositories.SessionRepository
import com.hybrid.flowtrack.domain.app.setting.repositories.SettingsRepository
import com.hybrid.flowtrack.domain.app.transaction.repository.TransactionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoriesModule {

    @Binds
    abstract fun bindSettings(impl: SettingsRepositoryImpl):SettingsRepository

    @Binds
    abstract fun bindSession(impl: SessionRepositoryImpl): SessionRepository

    @Binds
    abstract fun bindAuth(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    abstract fun bindProfile(impl: ProfileRepositoryImpl): ProfileRepository

    @Binds
    abstract fun bindTransaction(impl: TransactionRepositoryImpl): TransactionRepository

    @Binds
    abstract fun bindGoal(impl: GoalRepositoryImpl): GoalRepository
}