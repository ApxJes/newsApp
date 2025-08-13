package com.example.composewithpaging3

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavArgument
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.composewithpaging3.domain.model.Article
import com.example.composewithpaging3.presentation.breakingnewsScreen.BreakingNewsScreen
import com.example.composewithpaging3.presentation.previewScreen.PreviewScreen
import com.google.gson.Gson

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomBar(navController) }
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
        }
    }
}