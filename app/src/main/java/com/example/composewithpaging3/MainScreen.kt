package com.example.composewithpaging3

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.composewithpaging3.domain.model.Article
import com.example.composewithpaging3.presentation.screen.breakingnewsScreen.BreakingNewsScreen
import com.example.composewithpaging3.presentation.screen.previewScreen.PreviewScreen
import com.example.composewithpaging3.presentation.screen.searchScreen.SearchScreen
import com.example.composewithpaging3.presentation.screen.webviewScreen.WebViewScreen
import com.google.gson.Gson

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute != Screen.DetailsPreviewScreen.route &&
                currentRoute != Screen.WebViewScreen.route
            ) {
                BottomBar(navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            modifier = modifier.padding(innerPadding),
            navController = navController,
            startDestination = Screen.BreakingNewsScreen.route
        ) {
            composable(route = Screen.BreakingNewsScreen.route) {
                BreakingNewsScreen(onArticleClick = { article ->
                    navController.navigate(Screen.DetailsPreviewScreen.createRoute(article))
                })
            }

            composable(route = Screen.SearchNewsScreen.route) {
                SearchScreen(
                    navController = navController,
                    onArticleClick = {article ->
                    navController.navigate(Screen.DetailsPreviewScreen.createRoute(article))
                })
            }

            composable(
                route = Screen.DetailsPreviewScreen.route,
                arguments = listOf(navArgument("articleJson"){
                    type = NavType.StringType
                })
            ) {
                backStackEntry ->
                val articleJson = backStackEntry.arguments?.getString("articleJson") ?: ""
                val article = Gson().fromJson(articleJson, Article::class.java)

                PreviewScreen(
                    article = article,
                    navController = navController
                )
            }

            composable(
                route = Screen.WebViewScreen.route,
                arguments = listOf(navArgument("url") {
                    type = NavType.StringType
                })
            ) { backStackEntry ->
                val url = backStackEntry.arguments?.getString("url") ?: ""
                WebViewScreen(
                    navController = navController,
                    url = url
                )
            }
        }
    }
}