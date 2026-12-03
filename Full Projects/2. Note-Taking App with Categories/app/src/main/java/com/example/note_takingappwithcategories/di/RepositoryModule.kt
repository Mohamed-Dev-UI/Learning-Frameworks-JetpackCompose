package com.example.note_takingappwithcategories.di

import com.example.note_takingappwithcategories.data.repository.TagRepositoryImpl
import com.example.note_takingappwithcategories.data.repository.TaskRepositoryImpl
import com.example.note_takingappwithcategories.domain.repository.TagRepository
import com.example.note_takingappwithcategories.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindTaskRepository(impl: TaskRepositoryImpl): TaskRepository

    @Binds
    @Singleton
    abstract fun bindTagRepository(impl: TagRepositoryImpl): TagRepository
}