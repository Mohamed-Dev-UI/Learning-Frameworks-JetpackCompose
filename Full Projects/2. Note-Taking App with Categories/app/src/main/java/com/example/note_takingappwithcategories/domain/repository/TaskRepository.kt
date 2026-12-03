package com.example.note_takingappwithcategories.domain.repository

import com.example.note_takingappwithcategories.domain.model.Task
import com.example.note_takingappwithcategories.domain.model.TaskWithTags
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getTasksWithTags(): Flow<List<TaskWithTags>>
    suspend fun getTaskWithTags(taskId: Long): TaskWithTags?
    suspend fun insertTask(task: Task, tagIds: Set<Long>): Long
    suspend fun updateTask(task: Task)
    suspend fun toggleTaskCompletion(taskId: Long)
    suspend fun deleteTask(taskId: Long)

    suspend fun addTagsToTask(taskId: Long, tagIds: Set<Long>)
    suspend fun deleteTagsFromTask(taskId: Long, tagIds: Set<Long>)
}