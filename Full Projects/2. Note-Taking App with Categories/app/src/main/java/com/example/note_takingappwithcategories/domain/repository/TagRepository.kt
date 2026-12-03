package com.example.note_takingappwithcategories.domain.repository

import com.example.note_takingappwithcategories.domain.model.Tag
import com.example.note_takingappwithcategories.domain.model.TagWithTasks
import kotlinx.coroutines.flow.Flow

interface TagRepository {
    fun getTagsWithTasks(): Flow<List<TagWithTasks>>
    suspend fun getTagWithTasks(tagId: Long): TagWithTasks?
    suspend fun insertTag(tag: Tag): Long
    suspend fun updateTag(tag: Tag)
    suspend fun deleteTag(tagId: Long)
}