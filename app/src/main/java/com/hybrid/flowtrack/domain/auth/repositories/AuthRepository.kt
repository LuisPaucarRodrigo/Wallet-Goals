package com.hybrid.flowtrack.domain.auth.repositories

import com.hybrid.flowtrack.core.util.Result
import com.hybrid.flowtrack.domain.auth.entities.Auth
import com.hybrid.flowtrack.domain.auth.entities.ChangePassword

interface AuthRepository {
    suspend fun verifyAuth(auth: Auth): Result<Unit>
    suspend fun insertAuth(auth: Auth): Result<Unit>
    suspend fun updatePassword(changePassword: ChangePassword): Result<Unit>
}