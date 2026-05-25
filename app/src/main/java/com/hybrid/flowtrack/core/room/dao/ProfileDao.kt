package com.hybrid.flowtrack.core.room.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.hybrid.flowtrack.core.room.entities.profile.ProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {

    @Query("SELECT * FROM ProfileTable WHERE id = 1")
    fun getProfile(): Flow<ProfileEntity?>

    @Upsert
    suspend fun updateProfile(profile: ProfileEntity)
}