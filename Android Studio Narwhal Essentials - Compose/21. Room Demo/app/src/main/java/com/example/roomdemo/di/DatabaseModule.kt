package com.example.roomdemo.di

import android.content.Context
import com.example.roomdemo.data.ProductRoomDatabase
import com.example.roomdemo.data.dao.ProductDao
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
    fun provideTaskDatabase(@ApplicationContext context: Context): ProductRoomDatabase =
        ProductRoomDatabase.getInstance(context)

    @Provides
    fun provideProductDao(database: ProductRoomDatabase): ProductDao = database.productDao()
}