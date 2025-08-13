package com.example.composewithpaging3.presentation.screen.breakingnewsScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun NewsCard(
    title: String,
    description: String,
    publishedAt: String,
    urlToImage: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(130.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),

    ) {
        Row(
            modifier = modifier
                .padding(8.dp)
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
           Card(
               modifier = modifier
                   .size(100.dp)
                   .fillMaxHeight(),
               shape = RoundedCornerShape(12.dp),
               elevation = CardDefaults.cardElevation(4.dp)
           ) {
               AsyncImage(
                   model = urlToImage,
                   contentDescription = null,
                   contentScale = ContentScale.Crop,
                   modifier = modifier.fillMaxSize()
               )
           }

            Spacer(modifier = modifier.width(8.dp))
            Column(
                modifier = modifier.weight(1f).fillMaxHeight()
            ) {
                Text(
                    text = title,
                    maxLines = 1,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = modifier.height(4.dp))
                Text(
                    text = description,
                    maxLines = 3,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.LightGray,
                    overflow = TextOverflow.Ellipsis,
                    modifier = modifier.weight(1f)
                )

                Spacer(modifier = modifier.height(4.dp))
                Text(
                    text = publishedAt,
                    maxLines = 3,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.LightGray,
                    overflow = TextOverflow.Ellipsis,
                    modifier = modifier.align(Alignment.End)
                )
            }
        }
    }
}