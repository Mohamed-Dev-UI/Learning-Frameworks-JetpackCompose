package com.example.note_takingappwithcategories.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.note_takingappwithcategories.data.entity.TaskEntity
import com.example.note_takingappwithcategories.data.entity.TaskTagCrossRef
import com.example.note_takingappwithcategories.data.relation.TaskWithTagsRelation
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Transaction
    @Query("SELECT * FROM tasks ORDER BY created_at DESC")
    fun getTasksWithTags(): Flow<List<TaskWithTagsRelation>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskWithTags(taskId: Long): TaskWithTagsRelation?

    @Insert
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Query("UPDATE tasks SET is_completed = NOT is_completed WHERE id = :taskId")
    suspend fun toggleTaskCompletion(taskId: Long)

    @Query("DELETE FROM tasks WHERE id = :taskId")
    suspend fun deleteTask(taskId: Long)

    @Insert
    suspend fun insertTaskTagCrossRefs(crossRefs: List<TaskTagCrossRef>)

    @Query("DELETE FROM task_tag_cross_ref WHERE task_id = :taskId AND tag_id IN (:tagIds)")
    suspend fun deleteTaskTagCrossRefs(taskId: Long, tagIds: Set<Long>)
}