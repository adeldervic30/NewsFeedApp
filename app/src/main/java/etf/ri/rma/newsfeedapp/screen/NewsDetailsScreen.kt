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
import etf.ri.rma.newsfeedapp.data.NewsData
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun NewsDetailsScreen(navController: NavController, newsId: String) {
    val newsItem = remember {
        NewsData.getAllNews().find { it.uuid == newsId }
    }

    if (newsItem == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("News not found", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navController.popBackStack() }) {
                Text("Nazad")
            }
        }
        return
    }

    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val thisDate = try {
        LocalDate.parse(newsItem.publishedDate, formatter)
    } catch (e: Exception) {
        null
    }

    val relatedNews = if (thisDate != null) {
        NewsData.getAllNews()
            .filter { it.uuid != newsItem.uuid && it.category == newsItem.category }
            .sortedWith(
                compareBy(
                    { kotlin.math.abs(LocalDate.parse(it.publishedDate, formatter).toEpochDay() - thisDate.toEpochDay()) },
                    { it.title }
                )
            )
            .take(2)
    } else {
        emptyList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = newsItem.title,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.testTag("details_title")
        )
        Text(
            text = newsItem.snippet,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.testTag("details_snippet")
        )
        Text(
            text = "Kategorija: ${newsItem.category}",
            modifier = Modifier.testTag("details_category")
        )
        Text(
            text = "Izvor: ${newsItem.source}",
            modifier = Modifier.testTag("details_source")
        )
        Text(
            text = "Datum: ${try { LocalDate.parse(newsItem.publishedDate, formatter).format(outputFormatter) } catch (e: Exception) { newsItem.publishedDate }}",
            modifier = Modifier.testTag("details_date")
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Povezane vijesti iz iste kategorije", style = MaterialTheme.typography.titleMedium)

        relatedNews.forEachIndexed { index, item ->
            Text(
                text = item.title,
                modifier = Modifier
                    .clickable {
                        navController.navigate("details/${item.uuid}"){
                            popUpTo("details/${newsItem.uuid}") {
                                inclusive = true
                            }
                        }
                    }
                    .testTag("related_news_title_${index + 1}")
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
