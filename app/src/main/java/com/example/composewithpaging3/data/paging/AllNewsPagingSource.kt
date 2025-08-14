package com.example.composewithpaging3.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.composewithpaging3.data.mapper.toArticle
import com.example.composewithpaging3.data.remote.NewsApiService
import com.example.composewithpaging3.domain.model.Article

class AllNewsPagingSource(
    private val api: NewsApiService,
    private val query: String
): PagingSource<Int, Article>() {

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1) ?:
            state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1

        return try {
            val response = api.getAllNews(page = page, pageSize = params.loadSize, query = query)
            val article = response.articles?.mapNotNull { it?.toArticle() } ?: emptyList()
            LoadResult.Page(
                data = article,
                prevKey = if(page == 1) null else page - 1,
                nextKey = if(article.isEmpty()) null else page + 1
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}