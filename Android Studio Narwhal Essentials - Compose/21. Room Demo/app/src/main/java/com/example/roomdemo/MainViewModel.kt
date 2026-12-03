package com.example.roomdemo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomdemo.domain.usecase.DeleteProductUseCase
import com.example.roomdemo.domain.usecase.FindProductUseCase
import com.example.roomdemo.domain.usecase.GetAllProductsUseCase
import com.example.roomdemo.domain.usecase.AddProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val addProductUseCase: AddProductUseCase,
    private val deleteProductUseCase: DeleteProductUseCase,
    private val findProductUseCase: FindProductUseCase,
    private val getAllProductsUseCase: GetAllProductsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            getAllProductsUseCase()
                .onStart { _uiState.value = ProductUiState.Loading }
                .catch { e ->
                    _uiState.value = ProductUiState.Error(e.message ?: "Unknown error")
                }
                .collect { products ->
                    _uiState.value = ProductUiState.Success(products)
                }
        }
    }

    fun addProduct(productName: String, quantity: Int) {
        viewModelScope.launch {
            addProductUseCase(productName, quantity)
        }
    }

    fun deleteProduct(name: String) {
        viewModelScope.launch {
            deleteProductUseCase(name)
        }
    }

    fun findProduct(name: String) {
        viewModelScope.launch {
            findProductUseCase(name)
                .onStart { _uiState.value = ProductUiState.Loading }
                .catch { e ->
                    _uiState.value = ProductUiState.Error(e.message ?: "Unknown error")
                }
                .collect { products ->
                    _uiState.value = ProductUiState.Success(products)
                }
        }
    }
}