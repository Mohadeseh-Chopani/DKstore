package com.example.digikala.data.dataSource.local.ShoppingCard

import com.example.digikala.data.dataSource.local.ShoppingCardEntity
import kotlinx.coroutines.flow.Flow

interface ShoppingCardDataSource {
    suspend fun addProductToCard(product: ShoppingCardEntity)

    suspend fun deleteProductById(productId: Long)

    fun getProductsList(userId: String): Flow<List<ShoppingCardEntity>>

    suspend fun findProductById(productId: Long): Flow<ShoppingCardEntity?>

    suspend fun updateProductCount(productId: Long, newCount: Int)
}