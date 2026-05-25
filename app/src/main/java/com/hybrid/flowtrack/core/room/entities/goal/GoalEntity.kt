package com.hybrid.flowtrack.core.room.entities.goal

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.hybrid.flowtrack.domain.app.goal.entities.Category

@Entity(
    tableName = "GoalTable",
)
data class GoalEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long,
    val title: String,
    val target: Double,
    val category: Category,
    val deadLine: Long
)