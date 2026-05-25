package com.hybrid.flowtrack.domain.auth.validate

import javax.inject.Inject

class ValidatePasswordUseCase @Inject constructor() {
    fun normalize(text:String):String = text.trim()
    operator fun invoke(text:String,confirmText:String): Boolean{
        val normalized = normalize(text)
        val confirmNormalized = normalize(confirmText)
        if (normalized.isEmpty() || confirmNormalized.isEmpty()) return false
        if (normalized != confirmNormalized) return false
        return true
    }
}