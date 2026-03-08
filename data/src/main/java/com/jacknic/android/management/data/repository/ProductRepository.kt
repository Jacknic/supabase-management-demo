package com.jacknic.android.management.data.repository

import com.jacknic.android.management.data.dto.ProductDto
import com.jacknic.android.management.data.model.Product


interface ProductRepository {
    suspend fun createProduct(product: Product): Boolean
    suspend fun getProducts(): List<ProductDto>?
    suspend fun getProduct(id: String): ProductDto
    suspend fun deleteProduct(id: String)
    suspend fun updateProduct(
        id: String, name: String, price: Double, imageName: String, imageFile: ByteArray
    )
}