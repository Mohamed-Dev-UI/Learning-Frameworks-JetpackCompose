package com.example.note_takingappwithcategories.data.repository

import com.example.note_takingappwithcategories.data.dao.TagDao
import com.example.note_takingappwithcategories.data.mapper.toDomain
import com.example.note_takingappwithcategories.data.mapper.toEntity
import com.example.note_takingappwithcategories.domain.model.Tag
import com.example.note_takingappwithcategories.domain.model.TagWithTasks
import com.example.note_takingappwithcategories.domain.repository.TagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TagRepositoryImpl @Inject constructor(
    private val tagDao: TagDao
) : TagRepository {
    override fun getTagsWithTasks(): Flow<List<TagWithTasks>> =
        tagDao.getTagsWithTasks().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun getTagWithTasks(tagId: Long): TagWithTasks? =
        tagDao.getTagWithTasks(tagId)?.toDomain()

    override suspend fun insertTag(tag: Tag): Long {
        val entity = tag.toEntity()
        return tagDao.insertTag(entity)
    }

    override suspend fun updateTag(tag: Tag) {
        val entity = tag.toEntity()
        tagDao.updateTag(entity)
    }

    override suspend fun deleteTag(tagId: Long) {
        tagDao.deleteTag(tagId)
    }
}