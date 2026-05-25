package com.hybrid.flowtrack.domain.session.entities

import com.hybrid.flowtrack.data.session.SessionPreference

data class Session(
    val isLoggedIn: Boolean,
    val hasAccount: Boolean
)

fun SessionPreference.toDomain():Session{
    return Session(
        isLoggedIn = isLoggedIn,
        hasAccount = hasAccount
    )
}