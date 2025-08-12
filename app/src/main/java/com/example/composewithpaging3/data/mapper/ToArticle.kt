package com.example.composewithpaging3.data.mapper

import com.example.composewithpaging3.data.model.ArticleDto
import com.example.composewithpaging3.domain.model.Article

fun ArticleDto.toArticle(): Article {
    return Article(
        urlToImage = urlToImage ?: "https://www.google.com/url?sa=i&url=https%3A%2F%2Fdevelopers.elementor.com%2Fdocs%2Fhooks%2Fplaceholder-image%2F&psig=AOvVaw3An0G_bqDn_BZ9IjQVA3dp&ust=1755067581799000&source=images&cd=vfe&opi=89978449&ved=0CBUQjRxqFwoTCLDUzbHWhI8DFQAAAAAdAAAAABAW",
        url = url ?: "Unknown",
        title = title ?: "Unknown",
        description = description ?: "Unknown",
        publishedAt = publishedAt ?: "Unknown",
        author = author ?: "Unknown",
        content = content ?: "Unknown"
    )
}