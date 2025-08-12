package com.example.composewithpaging3.data.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.composewithpaging3.data.mapper.toArticle
import com.example.composewithpaging3.data.remote.NewsApiService
import com.example.composewithpaging3.domain.model.Article

class BreakingNewsPagingSource(
    private val api: NewsApiService
): PagingSource<Int, Article>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1

        return try {
            val response = api.getBreakingNews(page = page, pageSize = params.loadSize)
            val articles = response.articles?.mapNotNull { it?.toArticle() } ?: emptyList()
            Log.d("PagingSource", "Loaded ${articles.size} articles on page $page")
            LoadResult.Page(
                data = articles,
                prevKey = if(page == 1) null else page - 1,
                nextKey = if(articles.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            Log.e("PagingSource", "Error loading page $page", e)
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { position ->
            state.closestPageToPosition(position)?.prevKey?.plus(1) ?:
            state.closestPageToPosition(position)?.nextKey?.minus(1)
        }
    }
}