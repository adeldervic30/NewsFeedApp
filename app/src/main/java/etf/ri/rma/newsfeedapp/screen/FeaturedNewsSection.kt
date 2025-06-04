package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.model.NewsItem

@Composable
fun FeaturedNewsSection(
    featuredNews: List<NewsItem>,
    navController: NavController
) {
    if (featuredNews.isNotEmpty()) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Izdvojene vijesti",
                modifier = Modifier.padding(start = 8.dp, top = 8.dp, bottom = 4.dp)
            )

            LazyRow(
                contentPadding = PaddingValues(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(featuredNews, key = { it.uuid }) { item ->
                    val onClick = { navController.navigate("details/${item.uuid}") }
                    FeaturedNewsCard(item, onClick)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
