package com.example.note_takingappwithcategories.di

import android.content.Context
import com.example.note_takingappwithcategories.data.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        AppDatabase.getInstance(context)

    @Provides
    fun provideTaskDao(database: AppDatabase) = database.taskDao()
    @Provides
    fun provideTagDao(database: AppDatabase) = database.tagDao()
}