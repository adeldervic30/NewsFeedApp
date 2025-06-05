package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.NewsData
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import kotlinx.coroutines.flow.collectLatest
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import etf.ri.rma.newsfeedapp.model.NewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

val categoryDisplayToApi = mapOf(
    "Politika" to "politics",
    "Sport" to "sports",
    "Nauka/tehnologija" to "tech",
    "Zdravlje" to "general",
    "Sve" to "general"
)

fun mapToApiCategory(displayCategory: String): String {
    return categoryDisplayToApi[displayCategory] ?: "general"
}

@Composable
fun NewsFeedScreen(navController: NavController) {
    val allNews = remember { mutableStateListOf<NewsItem>() }

    var selectedCategory by rememberSaveable { mutableStateOf("Sve") }
    var sortOrder by rememberSaveable { mutableStateOf<SortOrder?>(null) }
    var selectedRange by rememberSaveable { mutableStateOf<Pair<String, String>?>(null) }
    var unwantedWords by rememberSaveable { mutableStateOf<List<String>>(emptyList()) }

    val outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle

    val newsDAO = remember { NewsDAO() }
    var featuredNews by remember { mutableStateOf<List<NewsItem>>(emptyList()) }

    LaunchedEffect(Unit) {
        navController.currentBackStackEntryFlow.collectLatest { backStackEntry ->
            backStackEntry.savedStateHandle.get<String>("selectedCategory")?.let {
                selectedCategory = it
                backStackEntry.savedStateHandle.remove<String>("selectedCategory")
            }
            backStackEntry.savedStateHandle.get<String>("selectedRange")?.let { rangeString ->
                val parts = rangeString.split("|")
                if (parts.size == 2) {
                    selectedRange = parts[0] to parts[1]
                }
                backStackEntry.savedStateHandle.remove<String>("selectedRange")
            }
            backStackEntry.savedStateHandle.get<String>("unwantedWords")?.let { wordsString ->
                unwantedWords = wordsString.split("|").filter { it.isNotBlank() }
                backStackEntry.savedStateHandle.remove<String>("unwantedWords")
            }
        }
    }

    LaunchedEffect(selectedCategory) {
        val apiCategory = mapToApiCategory(selectedCategory)
        if (selectedCategory != "Sve") {
            try {
                val newNews = newsDAO.getTopStoriesByCategory(apiCategory)
                allNews.clear()
                allNews.addAll(newsDAO.getAllNewsCached())
                featuredNews = newNews
            } catch (e: Exception) {
                featuredNews = emptyList()
            }
        } else {
            featuredNews = emptyList()
            allNews.clear()
            allNews.addAll(newsDAO.getAllNewsCached())
        }
    }

    val filteredNews = allNews
        .filter { newsItem -> selectedCategory == "Sve" || newsItem.category == mapToApiCategory(selectedCategory) }
        .filter { newsItem ->
            selectedRange?.let { range ->
                val (startString, endString) = range
                val startDate = LocalDate.parse(startString, outputFormatter)
                val endDate = LocalDate.parse(endString, outputFormatter)
                val newsDate = LocalDate.parse(newsItem.publishedDate, outputFormatter)
                newsDate in startDate..endDate
            } ?: true
        }
        .filter { newsItem ->
            unwantedWords.none { word ->
                newsItem.title.contains(word, ignoreCase = true) ||
                        newsItem.snippet.contains(word, ignoreCase = true)
            }
        }

    val sortedNews = when (sortOrder) {
        SortOrder.ASCENDING -> filteredNews.sortedBy { it.publishedDate }
        SortOrder.DESCENDING -> filteredNews.sortedByDescending { it.publishedDate }
        null -> filteredNews
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        FilterChips(
            selectedCategory = selectedCategory,
            onCategorySelected = {
                selectedCategory = it
                savedStateHandle?.set("selectedCategory", it)
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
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
            FilterChip(
                selected = false,
                onClick = { navController.navigate("/filters") },
                modifier = Modifier.testTag("filter_chip_more"),
                label = { Text("Više filtera") }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        FeaturedNewsSection(
            featuredNews = featuredNews,
            navController = navController
        )

        Spacer(modifier = Modifier.height(16.dp))

        NewsList(newsItems = sortedNews, selectedCategory, navController)
    }
}

enum class SortOrder {
    ASCENDING,
    DESCENDING
}
