package com.example.note_takingappwithcategories.data.mapper

import com.example.note_takingappwithcategories.data.entity.TagEntity
import com.example.note_takingappwithcategories.data.relation.TagWithTasksRelation
import com.example.note_takingappwithcategories.data.relation.TaskWithTagsRelation
import com.example.note_takingappwithcategories.domain.model.Tag
import com.example.note_takingappwithcategories.domain.model.TagWithTasks

fun TagEntity.toDomain() = Tag(
    id,
    title,
    description,
    color
)

fun Tag.toEntity() = TagEntity(
    id,
    title,
    description,
    color
)

fun TagWithTasksRelation.toDomain() = TagWithTasks(
    tag.toDomain(),
    tasks.map { it.toDomain() }.toSet()
)