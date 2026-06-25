package com.example.newsapp.presentation.screen.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.newsapp.domain.model.Article
import com.example.newsapp.presentation.screen.colors.AppColors
import newsapp.shared.generated.resources.Res
import newsapp.shared.generated.resources.heart
import newsapp.shared.generated.resources.heart_filled
import newsapp.shared.generated.resources.placeholder
import org.jetbrains.compose.resources.painterResource

@Composable
fun NewsCard(
    data: Article,
    onFavoriteClick: () -> Unit,
    isFavorite: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().padding(8.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.GraySurface
        )
    ) {

        Row(
            Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = data.imageUrl,
                contentDescription = data.title,
                modifier = Modifier.size(100.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(Res.drawable.placeholder),
                error = painterResource(Res.drawable.placeholder)
            )

            Column(
                modifier = Modifier.weight(1f).padding(16.dp)
            ) {

                Text(
                    text = data.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.GrayHeadline,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Text(
                    text = data.publishedAt,
                    color = AppColors.GrayBody,
                    style = MaterialTheme.typography.labelSmall
                )
            }

            HeartIcon(
                onFavoriteClick = onFavoriteClick, isFavorite = isFavorite
            )
        }
    }
}

@Composable
private fun HeartIcon(
    onFavoriteClick: () -> Unit, isFavorite: Boolean
) {
    IconButton(
        onClick = onFavoriteClick
    ) {
        Image(
            painter = painterResource(
                if (isFavorite) Res.drawable.heart_filled
                else Res.drawable.heart
            ), contentDescription = "Favorite", modifier = Modifier.size(24.dp)
        )
    }
}

@Preview
@Composable
private fun Preview() {
    NewsCard(
        data = Article(
            title = "Test",
            description = "Test",
            imageUrl = "Test",
            publishedAt = "Test",
            articleUrl = "Test",
            author = "",
            sourceName = "",
            content = "",
            isFavorite = false
        ), onFavoriteClick = {}, isFavorite = false
    )
}