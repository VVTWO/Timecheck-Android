package com.example.timecheck.features.attendance

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.timecheck.data.models.AttendanceRecord
import com.example.timecheck.data.models.AttendanceStats
import com.example.timecheck.data.models.AttendanceType
import com.example.timecheck.data.repositories.AttendanceRepository
import com.example.timecheck.data.repositories.AttendanceRepositoryProtocol
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Estado observable de la pantalla Asistencia.
 * Equivale a las propiedades @Published de AttendanceViewModel en iOS.
 */
data class AttendanceUiState(
    val currentMonth: YearMonth = YearMonth.now(),
    val selectedDay: Int? = null,
    val attendanceData: Map<Int, AttendanceRecord> = sampleAttendance,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
) {
    /** Espejo de la propiedad calculada `stats` en iOS. */
    val stats: AttendanceStats get() = AttendanceStats.from(attendanceData.values)

    /** Registro del dia seleccionado, si hay alguno. */
    val selectedRecord: AttendanceRecord? get() = selectedDay?.let { attendanceData[it] }

    /** Espejo de `monthName`, con el mismo locale es-MX que usa iOS. */
    val monthName: String
        get() = currentMonth
            .format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale.forLanguageTag("es-MX")))
            .replaceFirstChar { it.uppercase(Locale.forLanguageTag("es-MX")) }

    companion object {
        /** Datos de ejemplo, identicos a los del ViewModel de iOS. */
        val sampleAttendance: Map<Int, AttendanceRecord> = mapOf(
            1 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
            2 to AttendanceRecord(AttendanceType.PRESENT, "7:58 AM", "5:02 PM"),
            3 to AttendanceRecord(AttendanceType.LATE, "8:15 AM", "5:00 PM"),
            4 to AttendanceRecord(AttendanceType.PRESENT, "8:02 AM", "5:05 PM"),
            5 to AttendanceRecord(AttendanceType.PRESENT, "7:55 AM", "4:58 PM"),
            8 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
            9 to AttendanceRecord(AttendanceType.PRESENT, "7:59 AM", "5:01 PM"),
            10 to AttendanceRecord(AttendanceType.LATE, "8:12 AM", "5:00 PM"),
            11 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
            12 to AttendanceRecord(AttendanceType.PRESENT, "7:57 AM", "4:59 PM"),
            15 to AttendanceRecord(AttendanceType.PRESENT, "8:03 AM", "5:02 PM"),
            16 to AttendanceRecord(AttendanceType.ABSENT, "", ""),
            17 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
            18 to AttendanceRecord(AttendanceType.PRESENT, "7:58 AM", "5:01 PM"),
            19 to AttendanceRecord(AttendanceType.PRESENT, "8:01 AM", "5:00 PM"),
            22 to AttendanceRecord(AttendanceType.PRESENT, "7:59 AM", "5:02 PM"),
            23 to AttendanceRecord(AttendanceType.LATE, "8:18 AM", "5:00 PM"),
            24 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
            26 to AttendanceRecord(AttendanceType.PRESENT, "8:02 AM", "5:01 PM"),
            29 to AttendanceRecord(AttendanceType.PRESENT, "8:00 AM", "5:00 PM"),
            30 to AttendanceRecord(AttendanceType.PRESENT, "7:58 AM", "5:02 PM"),
            31 to AttendanceRecord(AttendanceType.PRESENT, "8:01 AM", "5:00 PM"),
        )
    }
}

/**
 * Espejo de Features/Attendance/AttendanceViewModel.swift.
 * El repositorio se inyecta por constructor para poder sustituirlo en tests,
 * igual que en la version iOS.
 */
class AttendanceViewModel(
    private val repository: AttendanceRepositoryProtocol = AttendanceRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AttendanceUiState())
    val uiState: StateFlow<AttendanceUiState> = _uiState.asStateFlow()

    /** Selecciona un dia, o lo deselecciona si ya estaba activo. */
    fun selectDay(day: Int) {
        _uiState.update { state ->
            state.copy(selectedDay = if (state.selectedDay == day) null else day)
        }
    }

    fun clearSelection() {
        _uiState.update { it.copy(selectedDay = null) }
    }

    /** Avanza o retrocede el mes mostrado y limpia la seleccion. */
    fun changeMonth(delta: Long) {
        _uiState.update { state ->
            state.copy(currentMonth = state.currentMonth.plusMonths(delta), selectedDay = null)
        }
    }

    fun loadAttendance(employeeId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val month = _uiState.value.currentMonth
                val records = repository.fetchMonthlyAttendance(employeeId, month)
                // Si el backend aun no responde datos, conservamos lo que ya se muestra.
                if (records.isNotEmpty()) {
                    _uiState.update { it.copy(attendanceData = records) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun checkIn() {
        viewModelScope.launch {
            try {
                repository.checkIn()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    fun checkOut() {
        viewModelScope.launch {
            try {
                repository.checkOut()
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message) }
            }
        }
    }
}
