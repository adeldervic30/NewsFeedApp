package etf.ri.rma.newsfeedapp.screen

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.model.NewsItem

@Composable
fun NewsFeedScreen() {
    val allNews = remember { NewsData.getAllNews() }
    var selectedCategory by remember { mutableStateOf("Sve") }

    val filteredNews = when (selectedCategory) {
        "Sve" -> allNews
        else -> allNews.filter { it.category == selectedCategory }
    }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        FilterChips(
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )
        NewsList(newsItems = filteredNews, selectedCategory)
    }
}
