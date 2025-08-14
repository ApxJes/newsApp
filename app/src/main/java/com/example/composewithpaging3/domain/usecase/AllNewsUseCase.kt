package com.example.composewithpaging3.domain.usecase

import androidx.paging.PagingData
import com.example.composewithpaging3.domain.model.Article
import com.example.composewithpaging3.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AllNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    operator fun invoke(query: String): Flow<PagingData<Article>> {
        return repository.getAllNews(query = query).flow
    }
}