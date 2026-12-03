package com.example.roomdemo.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.roomdemo.data.dao.ProductDao
import com.example.roomdemo.data.entity.ProductEntity

@Database(
    entities = [
        ProductEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ProductRoomDatabase : RoomDatabase() {
    companion object {
        fun getInstance(context: Context): ProductRoomDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                ProductRoomDatabase::class.java,
                "product_database"
            ).build()
        }
    }

    abstract fun productDao(): ProductDao
}