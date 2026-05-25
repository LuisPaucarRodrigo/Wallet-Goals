package com.hybrid.flowtrack.data.session

import com.hybrid.flowtrack.domain.session.entities.Session

data class SessionPreference(
    val isLoggedIn: Boolean,
    val hasAccount: Boolean
)

fun Session.toSessionPreference(): SessionPreference{
    return SessionPreference(
        isLoggedIn = isLoggedIn,
        hasAccount = hasAccount
    )
}