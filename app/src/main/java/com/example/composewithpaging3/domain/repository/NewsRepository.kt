package com.example.composewithpaging3.domain.repository

import androidx.paging.Pager
import com.example.composewithpaging3.domain.model.Article

interface NewsRepository {

    fun getBreakingNews(): Pager<Int, Article>

    fun getAllNews(query: String): Pager<Int, Article>
}