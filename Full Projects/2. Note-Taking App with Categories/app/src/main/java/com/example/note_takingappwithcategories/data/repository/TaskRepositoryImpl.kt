package com.example.note_takingappwithcategories.data.repository

import com.example.note_takingappwithcategories.data.dao.TaskDao
import com.example.note_takingappwithcategories.data.entity.TaskTagCrossRef
import com.example.note_takingappwithcategories.data.mapper.toDomain
import com.example.note_takingappwithcategories.data.mapper.toEntity
import com.example.note_takingappwithcategories.domain.model.Task
import com.example.note_takingappwithcategories.domain.model.TaskWithTags
import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {
    override fun getTasksWithTags(): Flow<List<TaskWithTags>> =
        taskDao.getTasksWithTags().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun getTaskWithTags(taskId: Long): TaskWithTags? =
        taskDao.getTaskWithTags(taskId)?.toDomain()

    override suspend fun insertTask(task: Task, tagIds: Set<Long>): Long {
        val entity = task.toEntity()
        val generatedId = taskDao.insertTask(entity)
        val taskId = if (task.id == 0L) generatedId else task.id
        addTagsToTask(taskId, tagIds)
        return taskId
    }

    override suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
    }

    override suspend fun toggleTaskCompletion(taskId: Long) {
        taskDao.toggleTaskCompletion(taskId)
    }

    override suspend fun deleteTask(taskId: Long) {
        taskDao.deleteTask(taskId)
    }

    override suspend fun addTagsToTask(taskId: Long, tagIds: Set<Long>) {
        val crossRefs = tagIds.map { tagId ->
            TaskTagCrossRef(taskId, tagId)
        }
        taskDao.insertTaskTagCrossRefs(crossRefs)
    }

    override suspend fun deleteTagsFromTask(taskId: Long, tagIds: Set<Long>) {
        taskDao.deleteTaskTagCrossRefs(taskId, tagIds)
    }
}