package com.example.note_takingappwithcategories.domain.usecase.task

import com.example.note_takingappwithcategories.domain.model.Task
import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskDetailsUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task) {
        repository.updateTask(task)
    }
}