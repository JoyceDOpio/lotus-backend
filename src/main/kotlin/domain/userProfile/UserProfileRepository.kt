package domain.userProfile

import db.UserProfileDAO
import db.UserProfileTable
import db.userProfileDaoToModel
import db.withTransaction
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class UserProfileRepository: IUserProfileRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun addUserProfile(id: Uuid, userProfile: UserProfile): Unit = withTransaction {
        UserProfileDAO.new(id) {
            name = userProfile.name
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun editUserProfile(id: Uuid, userProfile: UserProfile): Int =
        withTransaction {
            UserProfileTable.update({ UserProfileTable.id eq id }) {
                it[name] = userProfile.name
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
}