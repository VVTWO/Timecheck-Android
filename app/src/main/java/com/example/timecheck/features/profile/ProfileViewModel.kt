package com.example.timecheck.features.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.timecheck.data.models.AttendanceStats
import com.example.timecheck.data.models.UserProfile
import com.example.timecheck.data.repositories.UserRepository
import com.example.timecheck.data.repositories.UserRepositoryProtocol
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Estado observable de la pantalla Perfil.
 * Equivale a las propiedades @Published de ProfileViewModel en iOS.
 */
data class ProfileUiState(
    val profile: UserProfile = UserRepository.placeholder,
    val stats: AttendanceStats = AttendanceStats(present = 22, late = 2, absent = 0),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    /** Fecha de ingreso formateada en es-MX, p. ej. "15 enero 2022". */
    val startDateFormatted: String
        get() = profile.startDate.format(
            DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.forLanguageTag("es-MX"))
        )
}

/**
 * Espejo de Features/Profile/ProfileViewModel.swift.
 */
class ProfileViewModel(
    private val repository: UserRepositoryProtocol = UserRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun loadProfile(userId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val profile = repository.fetchProfile(userId)
                _uiState.update { it.copy(profile = profile) }
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}
