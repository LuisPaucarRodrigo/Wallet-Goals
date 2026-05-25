package com.hybrid.flowtrack.domain.app.share.validate

import javax.inject.Inject

class ValidateBasicAmountUseCase @Inject constructor() {
    operator fun invoke(value: String): Boolean {
        val amount = value.toDoubleOrNull()
        if (amount == null) return false
        if (amount <= 0.0) return false
        return true
    }
}