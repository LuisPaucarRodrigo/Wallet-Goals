package com.hybrid.flowtrack.core.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.hybrid.flowtrack.core.room.entities.AuthEntity
import com.hybrid.flowtrack.domain.auth.entities.Auth

@Dao
interface AuthDao {

    @Query("Select * FROM AuthTable WHERE username = :username")
    suspend fun verifyAuth(username: String): AuthEntity?

    @Insert
    suspend fun insertAuth(authEntity: AuthEntity)

    @Query("SELECT * FROM AuthTable WHERE id = 1")
    suspend fun getUser(): AuthEntity

    @Query("UPDATE AuthTable SET password = :password WHERE id = 1")
    suspend fun updatePassword(password:String)

    @Query("DELETE FROM AuthTable WHERE id = :id")
    suspend fun deleteAuth(id:Long)
}