package com.example.composewithpaging3

import android.net.Uri
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.composewithpaging3.domain.model.Article
import com.google.gson.Gson

sealed class Screen(
    val route: String,
    val title: String? = null,
    val icon: ImageVector? = null
) {
    data object BreakingNewsScreen: Screen(
        route = "breaking_news",
        title = "Home",
        icon = Icons.Default.Warning
    )

    data object SearchNewsScreen: Screen(
        route = "search_screen",
        title = "Search",
        icon = Icons.Default.Search
    )

    data object DetailsPreviewScreen: Screen(
        route = "details_preview/{articleJson}"
    ) {
        fun createRoute(article: Article): String {
            val json = Uri.encode(Gson().toJson(article))
            return "details_preview/$json"
        }
    }

    data object WebViewScreen: Screen(
        route = "webview_screen/{url}"
    ) {
        fun createRoute(url: String): String {
            val encodeUrl = Uri.encode(url)
            return "webview_screen/$encodeUrl"
        }
    }
}