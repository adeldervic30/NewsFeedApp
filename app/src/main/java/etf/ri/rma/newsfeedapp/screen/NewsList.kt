package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.model.NewsItem

@Composable
fun NewsList(
    newsItems: List<NewsItem>,
    selectedCategory: String,
    navController: NavController
) {
    if (newsItems.isEmpty()) {
        val message = if (selectedCategory == "All") {
            "Nema pronađenih vijesti."
        } else {
            "Nema pronađenih vijesti u kategoriji $selectedCategory."
        }
        MessageCard(message)
    } else {
        LazyColumn(
            modifier = Modifier.testTag("news_list")
        ) {
            items(newsItems, key = { it.uuid }) { item ->
                val onClick = { navController.navigate("details/${item.uuid}") }

                if (item.isFeatured)
                    FeaturedNewsCard(item, onClick)
                else
                    StandardNewsCard(item, onClick)
            }

        }
    }
}
