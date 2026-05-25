package com.hybrid.flowtrack.core.room.entities.goal

import androidx.room.TypeConverter
import com.hybrid.flowtrack.domain.app.goal.entities.Category

class CategoryConverter {
    @TypeConverter
    fun fromCategory(category: Category): String = category.value

    @TypeConverter
    fun toCategory(value: String): Category {
        return Category.entries.firstOrNull {
            it.value == value
        } ?: Category.OTHERS
    }
}