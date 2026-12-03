package com.example.note_takingappwithcategories.domain.usecase.tag

import com.example.note_takingappwithcategories.domain.repository.TagRepository
import javax.inject.Inject

class DeleteTagUseCase @Inject constructor(
    private val repository: TagRepository
) {
    suspend operator fun invoke(tagId: Long) {
        repository.deleteTag(tagId)
    }
}