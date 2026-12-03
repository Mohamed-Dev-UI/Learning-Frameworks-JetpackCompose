package com.example.note_takingappwithcategories.domain.usecase.tag

import com.example.note_takingappwithcategories.domain.repository.TagRepository
import javax.inject.Inject

class GetTagsWithTasksUseCase @Inject constructor(
    private val repository: TagRepository
) {
    operator fun invoke() = repository.getTagsWithTasks()
}