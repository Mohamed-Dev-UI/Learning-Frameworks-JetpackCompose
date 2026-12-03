package com.example.note_takingappwithcategories.domain.usecase.tag

import com.example.note_takingappwithcategories.domain.model.Tag
import com.example.note_takingappwithcategories.domain.repository.TagRepository
import javax.inject.Inject

class AddTagUseCase @Inject constructor(
    private val repository: TagRepository
) {
    suspend operator fun invoke(title: String, description: String, color: Long): Long {
        val tag = Tag(
            title = title,
            description = description,
            color = color
        )
        return repository.insertTag(tag)
    }
}