package com.example.note_takingappwithcategories.domain.model

data class TagWithTasks(
    var tag: Tag,
    var tasks: Set<Task>
)