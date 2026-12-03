package com.example.roomdemo.domain.usecase

import com.example.roomdemo.domain.repository.ProductRepository
import javax.inject.Inject

class FindProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(name: String) = repository.findProduct(name)
}