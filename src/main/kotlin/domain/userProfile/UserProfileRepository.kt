package com.eternalfairy.domain.userProfile

import com.eternalfairy.db.UserProfileDAO
import com.eternalfairy.db.UserProfileTable
import com.eternalfairy.db.userProfileDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.domain.PostgresObject
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class UserProfileRepository: IUserProfileRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteUserProfile(id: Uuid): Boolean = withTransaction {
        val rowsDeleted = UserProfileTable.deleteWhere {
            UserProfileTable.id eq id
        }
        rowsDeleted == 1
    }

    override suspend fun insertUserProfile(userProfile: UserProfile): Unit = withTransaction {
        UserProfileDAO.Companion.new {
//            id = userProfile.id
//            createdAt = // TODO: insert timestamp with time zone
//            firstName = userProfile.firstName
//            lastName = userProfile.lastName
            name = userProfile.name
//            email = userProfile.email
//            cognitoSub = userProfile.cognitoSub
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getUserProfile(id: Uuid): UserProfile? = withTransaction {
        UserProfileDAO.Companion
            .find { (UserProfileTable.id eq id) }
            .limit(1)
            .map(::userProfileDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
//    override suspend fun updateUserProfile(userProfile: UserProfile) = withTransaction{
    override suspend fun updateUserProfile(userProfile: UserProfile): Int =
        withTransaction {
//        UserProfileTable.update({ UserProfileTable.id eq userProfile.id }) {
            UserProfileTable.update({ UserProfileTable.id eq userProfile.id }) {
//            it[firstName] = userProfile.firstName
//                it[firstName] = postgresObject.data.firstName
                it[name] = userProfile.name
//            it[lastName] = userProfile.lastName
//            it[email] = userProfile.email
//                it[email] = postgresObject.data.email
//            it[cognitoSub] = userProfile.cognitoSub
//                it[cognitoSub] = postgresObject.data.cognitoSub
            }
        }
}