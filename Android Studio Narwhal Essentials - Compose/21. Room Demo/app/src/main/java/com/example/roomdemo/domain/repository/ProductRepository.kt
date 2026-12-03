package com.example.roomdemo.domain.repository

import com.example.roomdemo.domain.model.Product
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun insertProduct(newProduct: Product)
    suspend fun deleteProduct(name: String)
    fun findProduct(name: String): Flow<List<Product>>
    fun getAllProducts(): Flow<List<Product>>
}