package com.example.roomdemo.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.roomdemo.domain.model.Product

@Entity(tableName = "Products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    @ColumnInfo(name = "product_name") var productName: String = "",
    var quantity: Int = 0
)

fun ProductEntity.toDomain() = Product(
    id,
    productName,
    quantity
)

fun Product.toEntity() = ProductEntity(
    id,
    productName,
    quantity
)