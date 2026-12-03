package com.example.note_takingappwithcategories.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.note_takingappwithcategories.domain.model.Task
import java.time.Instant

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) var id: Long = 0,
    var title: String,
    var description: String = "",
    @ColumnInfo("is_completed") var isCompleted: Boolean = false,
    @ColumnInfo("created_at") var createdAt: Instant
)