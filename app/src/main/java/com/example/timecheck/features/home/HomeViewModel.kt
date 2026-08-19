package com.example.timecheck.features.home

import androidx.lifecycle.ViewModel
import com.example.timecheck.data.models.AppModule
import com.example.timecheck.data.models.AttendanceStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado observable de la pantalla Home.
 * Equivale a las propiedades @Published de HomeViewModel en iOS.
 */
data class HomeUiState(
    val userFirstName: String = "Marlen",
    val favoriteModules: List<AppModule> = AppModule.all.take(4),
    val tiles: List<AppModule> = AppModule.all,
    val stats: AttendanceStats = AttendanceStats(present = 22, late = 2, absent = 0)
)

/**
 * Espejo de Features/Home/HomeViewModel.swift.
 * Mantiene los favoritos y el resumen de asistencia fuera de la vista, de modo
 * que HomeScreen queda como funcion de render sin estado propio.
 */
class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun removeFavorite(module: AppModule) {
        _uiState.update { state ->
            state.copy(favoriteModules = state.favoriteModules.filterNot { it.id == module.id })
        }
    }

    fun toggleFavorite(module: AppModule) {
        _uiState.update { state ->
            val isFavorite = state.favoriteModules.any { it.id == module.id }
            val updated = if (isFavorite) {
                state.favoriteModules.filterNot { it.id == module.id }
            } else {
                state.favoriteModules + module
            }
            state.copy(favoriteModules = updated)
        }
    }
}
