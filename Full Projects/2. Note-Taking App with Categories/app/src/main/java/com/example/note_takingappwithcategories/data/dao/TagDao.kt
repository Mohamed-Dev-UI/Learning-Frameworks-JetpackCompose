package com.example.note_takingappwithcategories.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.note_takingappwithcategories.data.entity.TagEntity
import com.example.note_takingappwithcategories.data.relation.TagWithTasksRelation
import kotlinx.coroutines.flow.Flow

@Dao
interface TagDao {
    @Transaction
    @Query("SELECT * FROM tags ORDER BY title")
    fun getTagsWithTasks(): Flow<List<TagWithTasksRelation>>

    @Transaction
    @Query("SELECT * FROM tags WHERE id = :tagId")
    suspend fun getTagWithTasks(tagId: Long): TagWithTasksRelation?

    @Insert
    suspend fun insertTag(tag: TagEntity): Long

    @Update
    suspend fun updateTag(tag: TagEntity)

    @Query("Delete FROM tags WHERE id = :tagId")
    suspend fun deleteTag(tagId: Long)
}