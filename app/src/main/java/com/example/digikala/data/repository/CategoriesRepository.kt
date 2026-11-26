package com.example.digikala.data.repository

import com.example.digikala.domain.models.category.CategoriesData
import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET

interface CategoriesRepository {
    @GET("categories/")
    suspend fun getCategoriesData(): Flow<CategoriesData>
}