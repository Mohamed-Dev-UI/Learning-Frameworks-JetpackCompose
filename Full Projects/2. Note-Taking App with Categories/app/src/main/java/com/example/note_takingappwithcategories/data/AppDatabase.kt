package com.example.note_takingappwithcategories.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.note_takingappwithcategories.data.converter.TimestampConverter
import com.example.note_takingappwithcategories.data.dao.TagDao
import com.example.note_takingappwithcategories.data.dao.TaskDao
import com.example.note_takingappwithcategories.data.entity.TagEntity
import com.example.note_takingappwithcategories.data.entity.TaskEntity
import com.example.note_takingappwithcategories.data.entity.TaskTagCrossRef

@Database(
    entities = [
        TaskEntity::class,
        TagEntity::class,
        TaskTagCrossRef::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(TimestampConverter::class)
abstract class AppDatabase : RoomDatabase() {
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }

    abstract fun taskDao(): TaskDao
    abstract fun tagDao(): TagDao
}