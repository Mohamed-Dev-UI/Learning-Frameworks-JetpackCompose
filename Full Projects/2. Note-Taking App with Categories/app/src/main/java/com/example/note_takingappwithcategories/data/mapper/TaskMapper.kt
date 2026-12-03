package com.example.note_takingappwithcategories.data.mapper

import com.example.note_takingappwithcategories.data.entity.TaskEntity
import com.example.note_takingappwithcategories.data.relation.TaskWithTagsRelation
import com.example.note_takingappwithcategories.domain.model.Task
import com.example.note_takingappwithcategories.domain.model.TaskWithTags

fun TaskEntity.toDomain() = Task(
    id,
    title,
    description,
    isCompleted,
    createdAt
)

fun Task.toEntity() = TaskEntity(
    id,
    title,
    description,
    isCompleted,
    createdAt
)

fun TaskWithTagsRelation.toDomain() = TaskWithTags(
    task.toDomain(),
    tags.map { it.toDomain() }.toSet()
)