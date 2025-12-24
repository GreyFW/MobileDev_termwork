package com.example.superheroapiusage

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.superheroapiusage.ui.screens.HeroDetailScreen
import com.example.superheroapiusage.ui.screens.HeroesScreen

@Composable
fun SuperheroRoot() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "heroes"
    ) {
        composable("heroes") {
            HeroesScreen(onHeroClick = { id ->
                navController.navigate("heroDetail/$id")
            })
        }
        composable(
            route = "heroDetail/{heroId}",
            arguments = listOf(
                navArgument("heroId") { type = NavType.StringType }
            )
        ) {
            HeroDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
