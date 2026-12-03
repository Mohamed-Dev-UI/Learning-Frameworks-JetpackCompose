package com.example.note_takingappwithcategories.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.ForeignKey.Companion.CASCADE
import androidx.room.Index

@Entity(
    tableName = "task_tag_cross_ref",
    primaryKeys = ["task_id", "tag_id"],
    foreignKeys = [
        ForeignKey(
            TaskEntity::class,
            ["id"],
            ["task_id"],
            onDelete = CASCADE
        ),
        ForeignKey(
            TagEntity::class,
            ["id"],
            ["tag_id"],
            onDelete = CASCADE
        )
    ],
    indices = [Index("task_id"), Index("tag_id")]
)
data class TaskTagCrossRef(
    @ColumnInfo("task_id") var taskId: Long,
    @ColumnInfo("tag_id") var tagId: Long
)
