package com.example.note_takingappwithcategories.domain.usecase.task

import com.example.note_takingappwithcategories.domain.model.Task
import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import java.time.Instant
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(title: String, description: String, tagIds: Set<Long>): Long {
        val task = Task(
            title = title,
            description = description,
            createdAt = Instant.now()
        )
        return repository.insertTask(task, tagIds)
    }
}