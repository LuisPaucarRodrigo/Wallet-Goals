package com.hybrid.flowtrack.core.room.entities.transaction

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.hybrid.flowtrack.core.room.entities.goal.GoalEntity
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionCategory
import com.hybrid.flowtrack.domain.app.transaction.entities.TransactionType

@Entity(
    tableName = "TransactionTable",
    foreignKeys = [
        ForeignKey(
            entity = GoalEntity::class,
            parentColumns = ["id"],
            childColumns = ["goal_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    @ColumnInfo("goal_id") val goalId: Long?,
    val type: TransactionType,
    val amount: Double,
    val category: TransactionCategory?,
    val date: Long
)
