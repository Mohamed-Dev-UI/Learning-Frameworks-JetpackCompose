package com.example.roomdemo.domain.usecase

import com.example.roomdemo.domain.model.Product
import com.example.roomdemo.domain.repository.ProductRepository
import javax.inject.Inject

class AddProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(
        productName: String,
        quantity: Int = 0
    ) {
        val product = Product(
            productName = productName,
            quantity = quantity
        )
        repository.insertProduct(product)
    }
}