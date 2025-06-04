package etf.ri.rma.newsfeedapp.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.model.NewsItem
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun NewsDetailsScreen(
    navController: NavController,
    newsId: String,
    newsDAO: NewsDAO
) {
    var newsItem by remember { mutableStateOf<NewsItem?>(null) }
    var relatedNews by remember { mutableStateOf<List<NewsItem>>(emptyList()) }

    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val outputFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy.")

    LaunchedEffect(newsId) {
        // Uzimamo vest iz keša
        newsItem = newsDAO.getAllNewsCached().find { it.uuid == newsId }

        newsItem?.let { currentNews ->
            val newsDate = try {
                LocalDate.parse(currentNews.publishedDate, inputFormatter)
            } catch (e: Exception) {
                null
            }

            if (newsDate != null) {
                relatedNews = newsDAO.getAllNewsCached()
                    .filter { it.category == currentNews.category && it.uuid != currentNews.uuid }
                    .sortedBy { kotlin.math.abs(LocalDate.parse(it.publishedDate, inputFormatter).toEpochDay() - newsDate.toEpochDay()) }
                    .take(2)
            } else {
                relatedNews = emptyList()
            }
        }
    }

    if (newsItem == null) {
        // Ako nije nađen nijedan podatak, pokazujemo poruku i dugme za povratak
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Vest nije pronađena", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { navController.popBackStack() }) {
                    Text("Nazad")
                }
            }
        }
        return
    }

    // Prikaz detalja
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = newsItem!!.title,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.testTag("details_title")
        )
        Text(
            text = newsItem!!.snippet,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.testTag("details_snippet")
        )
        Text("Kategorija: ${newsItem!!.category}", modifier = Modifier.testTag("details_category"))
        Text("Izvor: ${newsItem!!.source}", modifier = Modifier.testTag("details_source"))
        Text(
            "Datum: ${try { LocalDate.parse(newsItem!!.publishedDate, inputFormatter).format(outputFormatter) } catch (e: Exception) { newsItem!!.publishedDate }}",
            modifier = Modifier.testTag("details_date")
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Povezane vijesti iz iste kategorije",
            style = MaterialTheme.typography.titleMedium
        )

        relatedNews.forEachIndexed { index, item ->
            Text(
                text = item.title,
                modifier = Modifier
                    .clickable {
                        navController.navigate("details/${item.uuid}")
                    }
                    .testTag("related_news_title_${index + 1}")
                    .padding(vertical = 4.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.testTag("details_close_button")
        ) {
            Text("Zatvori detalje")
        }
    }
}
