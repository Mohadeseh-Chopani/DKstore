package com.example.digikala.data.repository

import com.example.digikala.domain.models.home.HomePageData
import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET

interface HomeRepository {
    @GET("home")
    fun getHomePageData(
    ): Flow<HomePageData>
}