package com.hybrid.flowtrack.domain.app.share.validate

import javax.inject.Inject

class ValidateBasicTextUseCase @Inject constructor (){
    fun normalize(text:String):String = text.trim()
    operator fun invoke(text:String): Boolean{
        val normalized = normalize(text)
        if (normalized.isEmpty()) return false
        if ("  " in normalized) return false
        return true
    }
}