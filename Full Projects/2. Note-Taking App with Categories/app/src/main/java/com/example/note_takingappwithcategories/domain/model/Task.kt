package com.example.note_takingappwithcategories.domain.model

import java.time.Instant

data class Task(
    var id: Long = 0L,
    var title: String,
    var description: String = "",
    var isCompleted: Boolean = false,
    var createdAt: Instant
)