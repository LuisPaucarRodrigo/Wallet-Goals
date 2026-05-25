package com.hybrid.flowtrack.domain.app.share.validate

import java.time.LocalDate
import javax.inject.Inject

class ValidateBasicDateUseCase @Inject constructor() {
    operator fun invoke(value: LocalDate?): Boolean {
        if (value == null) return false
        return true
    }
}