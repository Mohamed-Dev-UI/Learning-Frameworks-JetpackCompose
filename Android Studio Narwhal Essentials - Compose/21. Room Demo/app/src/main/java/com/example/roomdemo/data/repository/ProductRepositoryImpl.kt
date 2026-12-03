package com.example.roomdemo.data.repository

import com.example.roomdemo.data.dao.ProductDao
import com.example.roomdemo.data.entity.toDomain
import com.example.roomdemo.data.entity.toEntity
import com.example.roomdemo.domain.model.Product
import com.example.roomdemo.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val productDao: ProductDao
) : ProductRepository {
    override suspend fun insertProduct(newProduct: Product) {
        productDao.insertProduct(newProduct.toEntity())
    }

    override suspend fun deleteProduct(name: String) {
        productDao.deleteProduct(name)
    }

    override fun findProduct(name: String): Flow<List<Product>> =
        productDao.findProduct(name).map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getAllProducts(): Flow<List<Product>> =
        productDao.getAllProducts().map { entities ->
            entities.map { it.toDomain() }
        }
}