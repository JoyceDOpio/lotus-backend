package com.eternalfairy.domain.user

import com.eternalfairy.domain.PostgresObject
import com.eternalfairy.domain.user.User
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IUserRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteUser(id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun insertUser(user: User): Uuid?

//    @OptIn(ExperimentalUuidApi::class)
    suspend fun getUser(email: String): PostgresObject<User>?

    //    suspend fun updateUser(user: User): Int
    suspend fun updateUser(postgresObject: PostgresObject<User>): Int
}