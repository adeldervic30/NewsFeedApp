package etf.ri.rma.newsfeedapp.screen

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.newsfeedapp.data.NewsData


@Composable
fun NewsFeedScreen() {
    val allNews = remember { NewsData.getAllNews() }
    var selectedCategory by remember { mutableStateOf("Sve") }
    var sortOrder by remember { mutableStateOf<SortOrder?>(null) }

    val filteredNews = when (selectedCategory) {
        "Sve" -> allNews
        else -> allNews.filter { it.category == selectedCategory }
    }

    val sortedNews = when (sortOrder) {
        SortOrder.ASCENDING -> filteredNews.sortedBy { it.publishedDate }
        SortOrder.DESCENDING -> filteredNews.sortedByDescending { it.publishedDate }
        null -> filteredNews
    }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        FilterChips(
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = sortOrder == SortOrder.ASCENDING,
                onClick = {
                    sortOrder = if (sortOrder == SortOrder.ASCENDING) null else SortOrder.ASCENDING
                },
                modifier = Modifier.testTag("sort_chip_date_asc"),
                label = { Text("Datum ⇩") }
            )
            FilterChip(
                selected = sortOrder == SortOrder.DESCENDING,
                onClick = {
                    sortOrder = if (sortOrder == SortOrder.DESCENDING) null else SortOrder.DESCENDING
                },
                modifier = Modifier.testTag("sort_chip_date_desc"),
                label = { Text("Datum ⇧") }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        NewsList(newsItems = sortedNews, selectedCategory)
    }
}

enum class SortOrder {
    ASCENDING,
    DESCENDING
}