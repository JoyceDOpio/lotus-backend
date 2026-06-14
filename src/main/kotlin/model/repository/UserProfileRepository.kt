package com.eternalfairy.model.repository

import com.eternalfairy.db.GoalTable
import com.eternalfairy.db.GoalTable.priority
import com.eternalfairy.db.GoalTable.title
import com.eternalfairy.db.UserProfileDAO
import com.eternalfairy.db.UserProfileTable
import com.eternalfairy.db.userProfileDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.model.data.UserProfile
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class UserProfileRepository: IUserProfileRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteUserProfile(id: Uuid): Boolean = withTransaction{
        val rowsDeleted = UserProfileTable.deleteWhere {
            UserProfileTable.id eq id
        }
        rowsDeleted == 1
    }

    override suspend fun insertUserProfile(userProfile: UserProfile): Unit = withTransaction {
        UserProfileDAO.new {
//            id = userProfile.id
//            createdAt = // TODO: insert timestamp with time zone
            firstName = userProfile.firstName
            lastName = userProfile.lastName
            email = userProfile.email
            cognitoSub = userProfile.cognitoSub
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getUserProfileStream(id: Uuid): UserProfile? = withTransaction {
        UserProfileDAO
            .find { (UserProfileTable.id eq id) }
            .limit(1)
            .map(::userProfileDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun updateUserProfile(userProfile: UserProfile) = withTransaction{
        UserProfileTable.update({ UserProfileTable.id eq userProfile.id }) {
            it[firstName] = userProfile.firstName
            it[lastName] = userProfile.lastName
            it[email] = userProfile.email
            it[cognitoSub] = userProfile.cognitoSub
        }
    }
}