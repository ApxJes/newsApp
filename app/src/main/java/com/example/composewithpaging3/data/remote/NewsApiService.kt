package com.example.composewithpaging3.data.remote

import com.example.composewithpaging3.core.Constants.API_KEY
import com.example.composewithpaging3.data.model.NewsDto
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {

    @GET("v2/top-headlines")
    suspend fun getBreakingNews(
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int,
        @Query("apiKey") apiKey: String = API_KEY,
        @Query("country") country: String = "us",
        @Query("category") category: String = "business"
    ): NewsDto

    @GET("v2/everything")
    suspend fun getAllNews(
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int,
        @Query("q") query: String,
        @Query("apiKey") apiKey: String = API_KEY
    ): NewsDto
}