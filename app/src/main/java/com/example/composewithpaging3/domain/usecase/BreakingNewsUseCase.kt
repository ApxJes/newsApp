package com.example.composewithpaging3.domain.usecase

import androidx.paging.PagingData
import com.example.composewithpaging3.domain.model.Article
import com.example.composewithpaging3.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class BreakingNewsUseCase @Inject constructor(
    private val repository: NewsRepository
){
    operator fun invoke(): Flow<PagingData<Article>> {
        return repository.getBreakingNews().flow
    }
}