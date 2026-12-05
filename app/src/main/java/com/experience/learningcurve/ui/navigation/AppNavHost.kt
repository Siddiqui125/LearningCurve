package com.experience.learningcurve.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.experience.learningcurve.ui.pokemon.detail.PokemonDetailScreen
import com.experience.learningcurve.ui.pokemon.detail.PokemonDetailViewModel
import com.experience.learningcurve.ui.pokemon.list.PokemonListScreen
import com.experience.learningcurve.ui.pokemon.list.PokemonListViewModel

@Composable
fun AppNavHost(
    listViewModel: PokemonListViewModel,
    detailViewModel: PokemonDetailViewModel
) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            PokemonListScreen(
                viewModel = listViewModel,
                onItemClick = { pokemon ->
                    navController.navigate("detail/${pokemon.id}")
                }
            )
        }
        composable(
            route = "detail/{pokemonId}",
            arguments = listOf(navArgument("pokemonId") {
                type = NavType.IntType
            })
        ) { backstackEntry ->
            val pokemonId = backstackEntry.arguments?.getInt("pokemonId")
            PokemonDetailScreen(viewModel = detailViewModel, pokemonId = pokemonId ?: 0)

        }
    }
}