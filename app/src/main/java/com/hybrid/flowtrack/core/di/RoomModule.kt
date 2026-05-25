package com.hybrid.flowtrack.core.di

import android.content.Context
import androidx.room.Room
import com.hybrid.flowtrack.core.room.FlowTrackDatabase
import com.hybrid.flowtrack.core.room.dao.AuthDao
import com.hybrid.flowtrack.core.room.dao.GoalDao
import com.hybrid.flowtrack.core.room.dao.ProfileDao
import com.hybrid.flowtrack.core.room.dao.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RoomModule {

    @Provides
    @Singleton
    fun provideRoom(@ApplicationContext context: Context): FlowTrackDatabase {
        return Room.databaseBuilder(context, FlowTrackDatabase::class.java,"FlowTrack").build()
    }

    @Provides
    @Singleton
    fun provideAuthDao(db: FlowTrackDatabase): AuthDao{
        return db.getAuthDao()
    }

    @Provides
    @Singleton
    fun provideProfileDao(db: FlowTrackDatabase): ProfileDao{
        return db.getProfileDao()
    }

    @Provides
    @Singleton
    fun provideTransactionDao(db: FlowTrackDatabase): TransactionDao{
        return db.getTransactionDao()
    }

    @Provides
    @Singleton
    fun provideGoalDao(db: FlowTrackDatabase): GoalDao{
        return db.getGoalDao()
    }
}