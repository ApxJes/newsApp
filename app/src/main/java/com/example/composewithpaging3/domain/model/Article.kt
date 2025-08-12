package com.example.composewithpaging3.domain.model

data class Article(
    val urlToImage: String,
    val url: String,
    val title: String,
    val description: String,
    val publishedAt: String,
    val author: String,
    val content: String
)
