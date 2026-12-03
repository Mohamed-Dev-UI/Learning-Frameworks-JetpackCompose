package com.example.note_takingappwithcategories.domain.model

data class Tag(
    var id: Long = 0L,
    var title: String,
    var description: String = "",
    var color: Long
)