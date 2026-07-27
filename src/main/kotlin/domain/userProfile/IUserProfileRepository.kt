package domain.userProfile

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IUserProfileRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun addUserProfile(id: Uuid, userProfile: UserProfile)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun editUserProfile(id: Uuid, userProfile: UserProfile): Int

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getUserProfile(id: Uuid): UserProfile?
}