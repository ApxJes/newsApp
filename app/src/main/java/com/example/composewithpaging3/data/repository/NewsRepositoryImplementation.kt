package com.example.composewithpaging3.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.composewithpaging3.data.paging.AllNewsPagingSource
import com.example.composewithpaging3.data.paging.BreakingNewsPagingSource
import com.example.composewithpaging3.data.remote.NewsApiService
import com.example.composewithpaging3.domain.model.Article
import com.example.composewithpaging3.domain.repository.NewsRepository
import javax.inject.Inject

class NewsRepositoryImplementation @Inject constructor(
    private val api: NewsApiService
): NewsRepository {

    override fun getBreakingNews(): Pager<Int, Article> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { BreakingNewsPagingSource(api = api)}
        )
    }

    override fun getAllNews(query: String): Pager<Int, Article> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { AllNewsPagingSource(api = api, query = query) }
        )
    }
}