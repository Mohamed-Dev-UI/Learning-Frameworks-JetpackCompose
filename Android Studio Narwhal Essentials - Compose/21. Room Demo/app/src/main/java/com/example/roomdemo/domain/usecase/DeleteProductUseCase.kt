package com.example.roomdemo.domain.usecase

import com.example.roomdemo.domain.repository.ProductRepository
import javax.inject.Inject

class DeleteProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(name: String) {
        repository.deleteProduct(name)
    }
}