package com.example.chefconnect.data.repository

import com.example.chefconnect.data.model.MealResponse
import com.example.chefconnect.data.network.CategoryResponse
import com.example.chefconnect.data.network.MealApiService
import com.example.chefconnect.data.network.RetrofitClient

class MealRepository(private val api: MealApiService = RetrofitClient.instance) {

    suspend fun getMealsByCategory(category: String): MealResponse {
        return api.getMealsByCategory(category)
    }

    suspend fun searchMeals(query: String): MealResponse {
        return api.searchMeals(query)
    }

    suspend fun getCategories(): CategoryResponse {
        return api.getCategories()
    }
}