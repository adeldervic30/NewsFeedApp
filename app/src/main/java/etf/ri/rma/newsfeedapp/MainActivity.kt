package etf.ri.rma.newsfeedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import etf.ri.rma.newsfeedapp.data.network.NewsDAO
import etf.ri.rma.newsfeedapp.screen.FilterScreen
import etf.ri.rma.newsfeedapp.screen.NewsDetailsScreen
import etf.ri.rma.newsfeedapp.screen.NewsFeedScreen

class MainActivity : ComponentActivity() {

    private val newsDAO = NewsDAO() // kreiraj jedan NewsDAO ovde da deliš kroz ekrane

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "feed") {
                composable("feed") {
                    NewsFeedScreen(navController)
                }
                composable("/filters") {
                    FilterScreen(
                        navController = navController,
                        onApplyFilters = { category, dateRange, unwantedWords ->
                            println("Kategorija: $category")
                            println("Opseg datuma: $dateRange")
                            println("Nezeljene rijeci: $unwantedWords")
                        }
                    )
                }
                composable(
                    route = "details/{newsId}",
                    arguments = listOf(navArgument("newsId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("newsId") ?: return@composable
                    NewsDetailsScreen(
                        navController = navController,
                        newsId = id,
                        newsDAO = newsDAO
                    )
                }
            }
        }
    }
}
