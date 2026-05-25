package com.hybrid.flowtrack.core.room.entities.transaction

import androidx.room.TypeConverter
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionType

class TypeConverter {

    @TypeConverter
    fun fromType(type: TransactionType): String = type.value

    @TypeConverter
    fun toType(value: String): TransactionType {
        return TransactionType.entries.firstOrNull {
            it.value == value
        } ?: TransactionType.DEPOSIT
    }
}