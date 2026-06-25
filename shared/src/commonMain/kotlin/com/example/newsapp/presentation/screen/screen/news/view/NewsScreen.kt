package com.example.newsapp.presentation.screen.screen.news.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.newsapp.domain.model.Article
import com.example.newsapp.presentation.screen.composable.ErrorView
import com.example.newsapp.presentation.screen.composable.Loading
import com.example.newsapp.presentation.screen.composable.NewsCard
import com.example.newsapp.presentation.screen.screen.news.viewmodel.NewsIntent
import com.example.newsapp.presentation.screen.screen.news.viewmodel.NewsViewModel
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun NewsScreen(
    viewModel: NewsViewModel = koinViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()


    when {
        state.isLoading -> Loading()

        state.error != null ->
            ErrorView(state.error ?: "Something went wrong")

        else ->
            NewsScreenContent(
                news = state.news,
                onIntent = viewModel::onIntent
            )
    }
}


@Composable
private fun NewsScreenContent(
    news: List<Article>,
    onIntent: (NewsIntent) -> Unit,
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
                    text = "Latest News 📰",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )


                Spacer(
                    modifier = Modifier.height(6.dp)
                )


                Text(
                    text = "Discover the latest stories around the world",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }



        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {


            items(
                items = news,
                key = { it.articleUrl }
            ) { article ->


                Card(
                    modifier = Modifier.fillMaxWidth(),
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
                                NewsIntent.AddToFavorites(article)
                            )
                        },
                        isFavorite = article.isFavorite
                    )
                }
            }
        }
    }
}


