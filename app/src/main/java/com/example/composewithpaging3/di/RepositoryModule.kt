package com.example.composewithpaging3.di

import com.example.composewithpaging3.data.repository.NewsRepositoryImplementation
import com.example.composewithpaging3.domain.repository.NewsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun providesRepository(
        repositoryImplementation: NewsRepositoryImplementation
    ): NewsRepository
}