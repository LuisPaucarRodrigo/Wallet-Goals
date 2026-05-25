package com.hybrid.flowtrack.domain.app.setting.validate

import javax.inject.Inject

class ValidatePhoneNumberUseCase @Inject constructor() {
    fun normalizer(text:String):String = text.trim()
    operator fun invoke(text:String): Boolean{
        val normalized = normalizer(text)
        if (normalized.isEmpty()) return false
        if (" " in normalized) return false
        if (normalized.length != 8) return false
        return true
    }
}