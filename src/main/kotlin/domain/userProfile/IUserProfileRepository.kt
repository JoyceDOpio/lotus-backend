package com.eternalfairy.domain.userProfile

import com.eternalfairy.domain.PostgresObject
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IUserProfileRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteUserProfile(id: Uuid): Boolean

    suspend fun insertUserProfile(userProfile: UserProfile)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getUserProfile(id: Uuid): UserProfile?

//    suspend fun updateUserProfile(userProfile: UserProfile): Int
    suspend fun updateUserProfile(postgresObject: UserProfile): Int
}