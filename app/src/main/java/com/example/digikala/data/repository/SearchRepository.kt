package com.example.digikala.data.repository

import com.example.digikala.domain.models.search.SearchData
import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchRepository {

//    @GET("search/category-{categorySlug}/{brandSlug}/")
//    suspend fun getProductsByCategoryAndBrand(
//        @Path("categorySlug") categorySlug: String,
//        @Path("brandSlug") brandSlug: String
//    ): Flow<>

    @GET("search/")
    suspend fun getSearchData(
        @Query("q") query: String,
        @Query("page") page: Int,
    ): Flow<SearchData>
}