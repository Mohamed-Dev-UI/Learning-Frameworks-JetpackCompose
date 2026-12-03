package com.example.roomdemo.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.roomdemo.data.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Insert
    suspend fun insertProduct(product: ProductEntity)

    @Query("SELECT * FROM products WHERE product_name = :name")
    fun findProduct(name: String): Flow<List<ProductEntity>>

    @Query("DELETE FROM products WHERE product_name = :name")
    suspend fun deleteProduct(name: String)

    @Query("SELECT * FROM products")
    fun getAllProducts(): Flow<List<ProductEntity>>
}