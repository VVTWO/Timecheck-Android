package com.example.timecheck.data.repositories

import com.example.timecheck.core.persistence.PersistenceController
import com.example.timecheck.data.models.AttendanceRecord
import com.example.timecheck.data.network.APIClient
import com.example.timecheck.data.network.APIEndpoint
import com.example.timecheck.data.network.dto.AttendanceDTO
import com.example.timecheck.data.network.dto.EmptyBody
import com.example.timecheck.data.network.get
import com.example.timecheck.data.network.postVoid
import java.time.YearMonth

/**
 * Contrato del repositorio de asistencia.
 * Espejo de AttendanceRepositoryProtocol en iOS: permite inyectar un doble en
 * los ViewModels para tests.
 */
interface AttendanceRepositoryProtocol {
    suspend fun fetchMonthlyAttendance(employeeId: String, month: YearMonth): Map<Int, AttendanceRecord>
    suspend fun checkIn()
    suspend fun checkOut()
}

/**
 * Implementacion por defecto.
 * Espejo de Data/Repositories/AttendanceRepository.swift: intenta el backend y,
 * si falla, cae a la cache local.
 */
class AttendanceRepository(
    private val api: APIClient = APIClient.shared,
    private val cache: PersistenceController = PersistenceController.shared
) : AttendanceRepositoryProtocol {

    override suspend fun fetchMonthlyAttendance(
        employeeId: String,
        month: YearMonth
    ): Map<Int, AttendanceRecord> {
        val monthKey = month.toString()
        return try {
            // 1. Intentar desde el backend
            val dtos: List<AttendanceDTO> = api.get(APIEndpoint.Attendance(employeeId))
            val records = dtos.associate { it.toDomain() }
            cache.saveAttendance(employeeId, monthKey, records)
            records
        } catch (_: Exception) {
            // 2. Fallback a la cache local si no hay red
            cache.attendance(employeeId, monthKey)
        }
    }

    override suspend fun checkIn() {
        api.postVoid(APIEndpoint.AttendanceCheckIn, EmptyBody)
    }

    override suspend fun checkOut() {
        api.postVoid(APIEndpoint.AttendanceCheckOut, EmptyBody)
    }
}
