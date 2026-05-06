package com.example.chefconnect.data.network

import com.example.chefconnect.data.model.MealResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {
    @GET("filter.php")
    suspend fun getMealsByCategory(@Query("c") category: String): MealResponse

    @GET("search.php")
    suspend fun searchMeals(@Query("s") name: String): MealResponse

    @GET("categories.php")
    suspend fun getCategories(): CategoryResponse
}