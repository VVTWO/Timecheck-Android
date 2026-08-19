package com.example.timecheck.features.categories

import androidx.lifecycle.ViewModel
import com.example.timecheck.core.extensions.colorFromHex
import com.example.timecheck.core.theme.AppTheme
import com.example.timecheck.data.models.AppCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado observable de la pantalla Reportes.
 * Equivale a las propiedades @Published de CategoriesViewModel en iOS.
 */
data class CategoriesUiState(
    val searchText: String = "",
    val selectedTag: String = ALL_TAG,
    val tags: List<String> = listOf(ALL_TAG, "Reportes", "Asistencia", "Solicitudes"),
    val categories: List<AppCategory> = defaultCategories
) {
    /** Espejo de la propiedad calculada `filtered` en iOS. */
    val filtered: List<AppCategory>
        get() = categories.filter { category ->
            val matchesTag = selectedTag == ALL_TAG || category.tag == selectedTag
            val matchesSearch = searchText.isEmpty() ||
                category.title.contains(searchText, ignoreCase = true)
            matchesTag && matchesSearch
        }

    companion object {
        const val ALL_TAG = "Todos"

        val defaultCategories = listOf(
            AppCategory("Reporte Mensual", "chartBar", AppTheme.purplePrimary, "Reportes", "Estadísticas del mes"),
            AppCategory("Reporte Semanal", "chartLine", AppTheme.purpleLight, "Reportes", "Estadísticas de la semana"),
            AppCategory("Reporte Anual", "chartPie", AppTheme.purpleDark, "Reportes", "Resumen del año"),
            AppCategory("Horarios", "clock", AppTheme.orangePrimary, "Asistencia", "Ver mis horarios"),
            AppCategory("Registro QR", "qr", colorFromHex("#4CAF50"), "Asistencia", "Marcar asistencia"),
            AppCategory("Vacaciones", "beach", colorFromHex("#26C6DA"), "Solicitudes", "Solicitar días libres"),
        )
    }
}

/**
 * Espejo de Features/Categories/CategoriesViewModel.swift.
 * El filtrado por texto y por etiqueta vive aqui, no en la vista.
 */
class CategoriesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CategoriesUiState())
    val uiState: StateFlow<CategoriesUiState> = _uiState.asStateFlow()

    fun onSearchTextChange(text: String) {
        _uiState.update { it.copy(searchText = text) }
    }

    fun onTagSelected(tag: String) {
        _uiState.update { it.copy(selectedTag = tag) }
    }
}
