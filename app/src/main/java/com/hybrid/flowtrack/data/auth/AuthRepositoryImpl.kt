package com.hybrid.flowtrack.data.auth

import com.hybrid.flowtrack.core.room.dao.AuthDao
import com.hybrid.flowtrack.core.room.entities.toAuthEntity
import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.auth.entities.Auth
import com.hybrid.flowtrack.domain.auth.entities.ChangePassword
import com.hybrid.flowtrack.domain.auth.repositories.AuthRepository
import java.lang.Exception
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val dao: AuthDao
) : AuthRepository {
    override suspend fun verifyAuth(auth: Auth): Result<Unit> {
        return try {
            val entity = dao.verifyAuth(auth.username)
            when {
                entity == null -> Result.Error("The User doesn't exist")
                entity.password != auth.password -> Result.Error("Wrong Password")
                else -> Result.Success(Unit)
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    override suspend fun insertAuth(auth: Auth): Result<Unit> {
        return try {
            dao.insertAuth(auth.toAuthEntity())
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }

    override suspend fun updatePassword(changePassword: ChangePassword): Result<Unit> {
        return try {
            val user = dao.getUser()
            if (user.password != changePassword.currentPassword) return Result.Error("Wrong Password")
            dao.updatePassword(changePassword.newPassword)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown error")
        }
    }
}