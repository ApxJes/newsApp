package com.example.composewithpaging3.di

import com.example.composewithpaging3.data.remote.NewsApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NewsApiModule {

    @Provides
    @Singleton
    fun providesNewsApi(retrofit: Retrofit): NewsApiService {
        return retrofit.create<NewsApiService>(NewsApiService::class.java)
    }
}