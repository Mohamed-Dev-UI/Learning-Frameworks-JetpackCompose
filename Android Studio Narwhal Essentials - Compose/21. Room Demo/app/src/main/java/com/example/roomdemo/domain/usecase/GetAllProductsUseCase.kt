package com.example.roomdemo.domain.usecase

import com.example.roomdemo.domain.repository.ProductRepository
import javax.inject.Inject

class GetAllProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke() = repository.getAllProducts()
}