package com.example.groceryapp.retrofit

import com.example.groceryapp.model.CategoryItem
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getAllProducts(): List<CategoryItem>


}