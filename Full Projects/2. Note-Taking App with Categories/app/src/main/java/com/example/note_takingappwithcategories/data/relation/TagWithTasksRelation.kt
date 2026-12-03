package com.example.note_takingappwithcategories.data.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.note_takingappwithcategories.data.entity.TagEntity
import com.example.note_takingappwithcategories.data.entity.TaskEntity
import com.example.note_takingappwithcategories.data.entity.TaskTagCrossRef

data class TagWithTasksRelation(
    @Embedded val tag: TagEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            TaskTagCrossRef::class,
            parentColumn = "tag_id",
            entityColumn = "task_id"
        )
    )
    val tasks: List<TaskEntity>
)
