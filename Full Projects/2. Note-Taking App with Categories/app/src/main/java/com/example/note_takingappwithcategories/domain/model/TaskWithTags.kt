package com.example.note_takingappwithcategories.domain.model

data class TaskWithTags(
    var task: Task,
    var tags: Set<Tag>
)