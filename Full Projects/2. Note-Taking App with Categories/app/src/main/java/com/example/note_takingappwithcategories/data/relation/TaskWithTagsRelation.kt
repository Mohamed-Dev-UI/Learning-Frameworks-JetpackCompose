package com.example.note_takingappwithcategories.data.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.note_takingappwithcategories.data.entity.TagEntity
import com.example.note_takingappwithcategories.data.entity.TaskEntity
import com.example.note_takingappwithcategories.data.entity.TaskTagCrossRef

data class TaskWithTagsRelation(
    @Embedded val task: TaskEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            TaskTagCrossRef::class,
            parentColumn = "task_id",
            entityColumn = "tag_id"
        )
    )
    val tags: List<TagEntity>
)