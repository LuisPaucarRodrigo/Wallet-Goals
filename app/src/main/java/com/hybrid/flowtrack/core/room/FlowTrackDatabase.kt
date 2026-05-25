package com.hybrid.flowtrack.core.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.hybrid.flowtrack.core.room.dao.AuthDao
import com.hybrid.flowtrack.core.room.dao.GoalDao
import com.hybrid.flowtrack.core.room.dao.ProfileDao
import com.hybrid.flowtrack.core.room.dao.TransactionDao
import com.hybrid.flowtrack.core.room.entities.AuthEntity
import com.hybrid.flowtrack.core.room.entities.goal.CategoryConverter
import com.hybrid.flowtrack.core.room.entities.goal.GoalEntity
import com.hybrid.flowtrack.core.room.entities.profile.BirthDayConverter
import com.hybrid.flowtrack.core.room.entities.profile.NationalityConverter
import com.hybrid.flowtrack.core.room.entities.profile.ProfileConverter
import com.hybrid.flowtrack.core.room.entities.profile.ProfileEntity
import com.hybrid.flowtrack.core.room.entities.transaction.TransactionCategoryConverter
import com.hybrid.flowtrack.core.room.entities.transaction.TransactionEntity
import com.hybrid.flowtrack.core.room.entities.transaction.TypeConverter

@Database(
    entities = [
        AuthEntity::class,
        ProfileEntity::class,
        TransactionEntity::class,
        GoalEntity::class],
    version = 1
)
@TypeConverters(
    CategoryConverter::class, ProfileConverter::class, TypeConverter::class,
    TransactionCategoryConverter::class, BirthDayConverter::class, NationalityConverter::class
)
abstract class FlowTrackDatabase : RoomDatabase() {
    abstract fun getAuthDao(): AuthDao
    abstract fun getProfileDao(): ProfileDao
    abstract fun getTransactionDao(): TransactionDao
    abstract fun getGoalDao(): GoalDao
}