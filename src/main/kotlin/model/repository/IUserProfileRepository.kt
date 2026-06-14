package com.eternalfairy.model.repository

import com.eternalfairy.model.data.UserProfile
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IUserProfileRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteUserProfile(id: Uuid): Boolean

    suspend fun insertUserProfile(userProfile: UserProfile)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getUserProfileStream(id: Uuid): UserProfile?

    suspend fun updateUserProfile(userProfile: UserProfile): Int
}