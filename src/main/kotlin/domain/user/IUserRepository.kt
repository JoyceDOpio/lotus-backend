package domain.user

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IUserRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun addUser(user: User): Uuid?

    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteUser(id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun editUser(id: Uuid, user: User): Int

    suspend fun getUser(email: String): User?
}