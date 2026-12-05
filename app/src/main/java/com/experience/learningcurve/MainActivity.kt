package com.experience.learningcurve

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.experience.learningcurve.data.repository.PokemonRepositoryImpl
import com.experience.learningcurve.ui.theme.LearningCurveTheme
import com.experience.learningcurve.domain.usecase.GetPokemonUseCase
import com.experience.learningcurve.ui.navigation.AppNavHost
import com.experience.learningcurve.ui.pokemon.detail.PokemonDetailViewModel
import com.experience.learningcurve.ui.pokemon.list.PokemonListViewModel
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val repository by lazy {
        PokemonRepositoryImpl()
    }
    private val getPokemonUseCase by lazy { GetPokemonUseCase(repository) }
    private val listViewModel by lazy { PokemonListViewModel(repository) }
    private val detailViewModel by lazy { PokemonDetailViewModel(getPokemonUseCase) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningCurveTheme {
                AppNavHost(
                    listViewModel = listViewModel,
                    detailViewModel = detailViewModel
                )
            }
        }
    }
}
