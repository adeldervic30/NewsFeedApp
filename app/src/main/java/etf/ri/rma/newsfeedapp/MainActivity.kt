package etf.ri.rma.newsfeedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import etf.ri.rma.newsfeedapp.screen.FilterScreen
import etf.ri.rma.newsfeedapp.screen.NewsDetailsScreen
import etf.ri.rma.newsfeedapp.screen.NewsFeedScreen

class MainActivity : ComponentActivity() {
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
                        navController,
                        onApplyFilters = { category, dateRange, unwantedWords ->
                            println("Kategorija: $category")
                            println("Opseg datuma: $dateRange")
                            println("Nezeljene rijeci: $unwantedWords")
                        }
                    )
                }
                composable("details/{id}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id") ?: return@composable
                    NewsDetailsScreen(navController, id)
                }
            }
        }
    }
}