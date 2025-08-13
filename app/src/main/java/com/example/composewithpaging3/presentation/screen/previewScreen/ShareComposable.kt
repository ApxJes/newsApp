package com.example.composewithpaging3.presentation.screen.previewScreen

import android.content.Context
import android.content.Intent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

@Composable
fun ShareComposable(url: String) {
    val context = LocalContext.current

    IconButton(onClick = {
        shareNews(context, url)
    }) {
        Icon(
            imageVector = Icons.Default.Share,
            contentDescription = "share",
            tint = Color.White
        )
    }
}

fun shareNews(
    context: Context,
    url: String
) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        Intent.setType = "text/plain"
        putExtra(Intent.EXTRA_TEXT, url)
    }

    context.startActivity(Intent.createChooser(intent, "share news via"))
}