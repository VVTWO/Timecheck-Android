package com.example.timecheck.data.models

import java.time.LocalDate

/**
 * Perfil del colaborador.
 * Espejo de Data/Models/UserProfile.swift.
 */
data class UserProfile(
    val id: String,
    val name: String,
    val lastName: String,
    val position: String,
    val department: String,
    val email: String,
    val phone: String,
    val employeeId: String,
    val startDate: LocalDate
) {
    val fullName: String get() = "$name $lastName"
}
