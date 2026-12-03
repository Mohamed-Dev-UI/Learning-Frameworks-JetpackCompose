package com.example.note_takingappwithcategories.domain.usecase.task

import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskTagsUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long, newTagIds: Set<Long>) {
        val currentTaskWithTags = repository.getTaskWithTags(taskId)
        val currentTagIds = currentTaskWithTags?.tags?.map { it.id }?.toSet() ?: emptySet()

        val toAdd = newTagIds - currentTagIds
        val toRemove = currentTagIds - newTagIds

        if (toRemove.isNotEmpty()) repository.deleteTagsFromTask(taskId, toRemove)
        if (toAdd.isNotEmpty()) repository.addTagsToTask(taskId, toAdd)
    }
}