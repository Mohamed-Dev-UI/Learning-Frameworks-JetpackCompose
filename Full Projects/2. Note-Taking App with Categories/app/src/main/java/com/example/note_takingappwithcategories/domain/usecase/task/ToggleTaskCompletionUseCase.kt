package com.example.note_takingappwithcategories.domain.usecase.task

import com.example.note_takingappwithcategories.domain.model.Task
import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import javax.inject.Inject

class ToggleTaskCompletionUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long) {
        repository.toggleTaskCompletion(taskId)
    }
}