package com.hybrid.flowtrack.core.room.entities.transaction

import androidx.room.TypeConverter
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionCategory

class TransactionCategoryConverter {

    @TypeConverter
    fun fromCategory(type: TransactionCategory): String = type.value

    @TypeConverter
    fun toCategory(value: String): TransactionCategory {
        return TransactionCategory.entries.firstOrNull {
            it.value == value
        } ?: TransactionCategory.OTHERS
    }
}
