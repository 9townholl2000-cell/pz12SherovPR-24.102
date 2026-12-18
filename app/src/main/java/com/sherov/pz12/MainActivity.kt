package com.sherov.pz12

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.sherov.pz12.ui.DetailScreen
import com.sherov.pz12.ui.FavoritesScreen
import com.sherov.pz12.ui.HomeScreen
import com.sherov.pz12.ui.theme.Pz12Theme
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
data class DetailRoute(val movieId: Int)

@Serializable
object FavoritesRoute

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pz12Theme {
                MovieAppNavHost()
            }
        }
    }
}

@Composable
fun MovieAppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = HomeRoute) {
        composable<HomeRoute> {
            HomeScreen(
                onMovieClick = { id -> navController.navigate(DetailRoute(id)) },
                onFavoritesClick = { navController.navigate(FavoritesRoute) }
            )
        }
        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()
            DetailScreen(
                movieId = route.movieId,
                onBack = { navController.popBackStack() }
            )
        }
        composable<FavoritesRoute> {
            FavoritesScreen(
                onMovieClick = { id -> navController.navigate(DetailRoute(id)) },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
