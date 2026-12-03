package com.example.note_takingappwithcategories.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.note_takingappwithcategories.domain.model.Tag

@Entity(tableName = "tags")
data class TagEntity(
    @PrimaryKey(autoGenerate = true) var id: Long = 0,
    var title: String,
    var description: String = "",
    var color: Long
)