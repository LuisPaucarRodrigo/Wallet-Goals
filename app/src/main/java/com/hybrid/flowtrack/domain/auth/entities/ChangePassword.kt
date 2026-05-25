package com.hybrid.flowtrack.domain.auth.entities

data class ChangePassword(
    val currentPassword: String,
    val newPassword: String
)