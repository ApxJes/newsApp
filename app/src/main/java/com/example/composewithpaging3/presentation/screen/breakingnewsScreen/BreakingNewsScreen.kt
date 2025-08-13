package com.example.composewithpaging3.presentation.screen.breakingnewsScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.composewithpaging3.domain.model.Article
import com.example.composewithpaging3.presentation.viewmodel.BreakingNewsViewModel

@Composable
fun BreakingNewsScreen(
    modifier: Modifier = Modifier,
    viewModel: BreakingNewsViewModel = hiltViewModel(),
    onArticleClick: (Article) -> Unit,
) {
    val newsPagingData = viewModel.breakingNewsState.collectAsLazyPagingItems()

    when (val refreshState = newsPagingData.loadState.refresh) {
        is LoadState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        is LoadState.Error -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Error: ${refreshState.error.localizedMessage}",
                    color = Color.Red
                )
            }
        }
        else -> {
            LazyColumn(
                modifier = modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    count = newsPagingData.itemCount
                ) { index ->
                    val article = newsPagingData[index]
                    if (article != null) {
                        NewsCard(
                            title = article.title,
                            description = article.description,
                            publishedAt = article.publishedAt,
                            urlToImage = article.urlToImage,
                            onClick = { onArticleClick(article) }
                        )
                    }
                }
            }
        }
    }
}
