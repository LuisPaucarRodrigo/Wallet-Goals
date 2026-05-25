package com.hybrid.flowtrack.core.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.hybrid.flowtrack.domain.auth.entities.Auth

@Entity(tableName = "AuthTable")
data class AuthEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Long,
    val username:String,
    val password: String
)

fun Auth.toAuthEntity(): AuthEntity {
    return AuthEntity(
        id = id,
        username = username,
        password = password
    )
}
