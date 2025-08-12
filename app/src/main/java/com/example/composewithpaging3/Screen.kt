package com.example.composewithpaging3

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object BreakingNewsScreen: Screen(route = "breaking_news", title = "Home", icon = Icons.Default.Warning)
    data object SearchNewsScreen: Screen(route = "search_screen", title = "Search", icon = Icons.Default.Search)
}