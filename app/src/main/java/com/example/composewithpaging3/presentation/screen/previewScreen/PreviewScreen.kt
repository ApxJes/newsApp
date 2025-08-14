package com.example.composewithpaging3.presentation.screen.previewScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.composewithpaging3.Screen
import com.example.composewithpaging3.domain.model.Article

@Composable
fun PreviewScreen(
    article: Article,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 15.dp)
    ) {

        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    tint = Color.White,
                    contentDescription = "back",
                    modifier = modifier.size(24.dp)
                )
            }

            Text(
                text = "Preview",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontSize = 20.sp,
                modifier = modifier.weight(1f)
            )

            ShareComposable(url = article.url)
        }

        Spacer(modifier = modifier.height(20.dp))

        Card(
            modifier = modifier
                .fillMaxWidth()
                .height(250.dp),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            AsyncImage(
                model = article.urlToImage,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = modifier.fillMaxSize()
            )
        }

        Spacer(modifier = modifier.height(12.dp))
        Text(
            text = article.title,
            style = MaterialTheme.typography.headlineSmall,
            color = Color.White,
            fontSize = 16.sp,
            maxLines = 2,
            minLines = 2,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = modifier.height(12.dp))
        Text(
            text = article.content,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White,
            fontSize = 14.sp,
            maxLines = 5,
            minLines = 5,
            overflow = TextOverflow.Ellipsis,
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = Modifier.weight(1f))
        Button(
            onClick = {
                navController.navigate(Screen.WebViewScreen.createRoute(article.url))
            },
            modifier = modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray, contentColor = Color.White),
            elevation = ButtonDefaults.elevatedButtonElevation(4.dp)
        ) {
            Text(
                text = "Read full article on website",
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
            )
        }
    }
}