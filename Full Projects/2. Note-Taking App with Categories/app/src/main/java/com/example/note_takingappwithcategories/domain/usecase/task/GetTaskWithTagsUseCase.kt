package com.example.note_takingappwithcategories.domain.usecase.task

import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import javax.inject.Inject

class GetTaskWithTagsUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long) = repository.getTaskWithTags(taskId)
}