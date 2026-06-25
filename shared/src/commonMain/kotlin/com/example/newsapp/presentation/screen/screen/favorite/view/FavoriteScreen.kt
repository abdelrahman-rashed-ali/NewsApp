package com.example.newsapp.presentation.screen.screen.favorite.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.newsapp.domain.model.Article
import com.example.newsapp.presentation.screen.composable.ErrorView
import com.example.newsapp.presentation.screen.composable.Loading
import com.example.newsapp.presentation.screen.composable.NewsCard
import com.example.newsapp.presentation.screen.screen.favorite.viewmodel.FavoriteIntent
import com.example.newsapp.presentation.screen.screen.favorite.viewmodel.FavoriteViewModel
import newsapp.shared.generated.resources.Res
import newsapp.shared.generated.resources.heart
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun FavoriteScreen(
    viewModel: FavoriteViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onIntent(FavoriteIntent.GetFavoriteNews)
    }

    when {
        state.isLoading -> Loading()
        state.error != null -> ErrorView(state.error ?: "Something went wrong")
        else -> FavoriteScreenContent(
            favNews = state.news,
            onIntent = viewModel::onIntent
        )
    }
}


@Composable
private fun FavoriteScreenContent(
    favNews: List<Article>,
    onIntent: (FavoriteIntent) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "My Favorites ❤️",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(
                    text = "Your saved articles in one place",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }


        if (favNews.isEmpty()) {

            EmptyFavoritesView(
                modifier = Modifier.weight(1f)
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                items(
                    items = favNews,
                    key = { it.articleUrl }
                ) { article ->


                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 3.dp
                        )
                    ) {

                        NewsCard(
                            data = article,
                            onFavoriteClick = {
                                onIntent(
                                    FavoriteIntent.DeleteFromFavorites(
                                        article.articleUrl
                                    )
                                )
                            },
                            isFavorite = article.isFavorite
                        )
                    }
                }
            }
        }
    }
}



@Composable
private fun EmptyFavoritesView(
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {


        Card(
            modifier = Modifier.size(120.dp),
            shape = RoundedCornerShape(60.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {

            Image(
                painter = painterResource(Res.drawable.heart),
                contentDescription = null,
                modifier = Modifier
                    .padding(25.dp)
                    .fillMaxSize()
            )
        }


        Spacer(
            modifier = Modifier.height(20.dp)
        )


        Text(
            text = "No Favorites Yet",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )


        Spacer(
            modifier = Modifier.height(8.dp)
        )


        Text(
            text = "Save articles you love and find them here",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
