package com.example.timecheck.data.network.dto

import com.example.timecheck.data.models.AttendanceRecord
import com.example.timecheck.data.models.AttendanceType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * DTO de asistencia tal como lo devuelve el backend.
 * Espejo de Data/Network/DTOs/AttendanceDTO.swift, incluyendo el mapeo
 * snake_case -> camelCase que allí hace CodingKeys.
 */
@Serializable
data class AttendanceDTO(
    val day: Int,
    val type: String,
    @SerialName("entry_time") val entryTime: String,
    @SerialName("exit_time") val exitTime: String
) {
    /** Convierte el DTO al modelo de dominio, igual que `toDomain()` en iOS. */
    fun toDomain(): Pair<Int, AttendanceRecord> {
        val recordType = when (type) {
            "late" -> AttendanceType.LATE
            "absent" -> AttendanceType.ABSENT
            else -> AttendanceType.PRESENT
        }
        return day to AttendanceRecord(recordType, entryTime, exitTime)
    }
}

/** Cuerpo vacio para los POST de check-in y check-out. */
@Serializable
data object EmptyBody
