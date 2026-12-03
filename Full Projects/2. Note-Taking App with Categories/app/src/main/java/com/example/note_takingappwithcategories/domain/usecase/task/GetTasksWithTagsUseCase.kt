package com.example.note_takingappwithcategories.domain.usecase.task

import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import javax.inject.Inject

class GetTasksWithTagsUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke() = repository.getTasksWithTags()
}