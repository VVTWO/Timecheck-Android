package com.example.timecheck.data.repositories

import com.example.timecheck.core.persistence.PersistenceController
import com.example.timecheck.data.models.UserProfile
import com.example.timecheck.data.network.APIClient
import java.time.LocalDate

/**
 * Contrato del repositorio de usuario.
 * Espejo de UserRepositoryProtocol en iOS.
 */
interface UserRepositoryProtocol {
    suspend fun fetchProfile(userId: String): UserProfile
}

/**
 * Implementacion por defecto.
 * Espejo de Data/Repositories/UserRepository.swift. Igual que en iOS, el fetch
 * contra el backend todavia no esta conectado: se devuelve el perfil de ejemplo
 * para que la UI siga funcionando mientras se define el endpoint.
 */
class UserRepository(
    private val api: APIClient = APIClient.shared,
    private val cache: PersistenceController = PersistenceController.shared
) : UserRepositoryProtocol {

    override suspend fun fetchProfile(userId: String): UserProfile {
        // TODO: conectar con el backend y cachear el resultado
        // val dto: UserProfileDTO = api.get(APIEndpoint.UserProfile(userId))
        // return dto.toDomain()
        return placeholder
    }

    companion object {
        /** Perfil de ejemplo, alineado con el que usa ProfileViewModel en iOS. */
        val placeholder = UserProfile(
            id = "EMP001234",
            name = "Marlen",
            lastName = "Miranda",
            position = "Psicólogo Organizacional",
            department = "Tecnología",
            email = "marlene.garcia@empresa.com",
            phone = "+52 55 1234 5678",
            employeeId = "EMP001234",
            startDate = LocalDate.of(2022, 1, 15)
        )
    }
}
