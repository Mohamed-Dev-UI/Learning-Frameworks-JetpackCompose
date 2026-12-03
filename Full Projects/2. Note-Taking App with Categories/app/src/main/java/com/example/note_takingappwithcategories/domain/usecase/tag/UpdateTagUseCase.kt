package com.example.note_takingappwithcategories.domain.usecase.tag

import com.example.note_takingappwithcategories.domain.model.Tag
import com.example.note_takingappwithcategories.domain.repository.TagRepository
import javax.inject.Inject

class UpdateTagUseCase @Inject constructor(
    private val repository: TagRepository
) {
    suspend operator fun invoke(tag: Tag) {
        repository.updateTag(tag)
    }
}