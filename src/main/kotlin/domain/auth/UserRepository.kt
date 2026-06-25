package com.eternalfairy.domain.user

import com.eternalfairy.db.UserDAO
import com.eternalfairy.db.UserProfileDAO
import com.eternalfairy.db.UserProfileTable
import com.eternalfairy.db.UserProfileTable.name
import com.eternalfairy.db.UserTable
import com.eternalfairy.db.userDaoToModel
import com.eternalfairy.db.userProfileDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.domain.PostgresObject
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class UserRepository: IUserRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteUser(id: Uuid): Boolean = withTransaction {
        val rowsDeleted = UserTable.deleteWhere {
            UserTable.id eq id
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun insertUser(user: User): Uuid? {
//    = withTransaction {
//        UserDAO.Companion.new {
////            id = user.id
////            createdAt = // TODO: insert timestamp with time zone
////            firstName = user.firstName
////            lastName = user.lastName
//            email = user.email
//            password = user.password
//            salt = user.salt
//        }
//    }
        val insertId = transaction {
            val id = UserTable.insert {
                it[this.email] = user.email
                it[this.password] = user.password
                it[this.salt] = salt
            } get UserTable.id

            return@transaction id.value
        }
        return insertId
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getUser(email: String): PostgresObject<User>? = withTransaction {
        UserDAO
            .find { (UserTable.email eq email) }
            .limit(1)
            .map(::userDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun updateUser(postgresObject: PostgresObject<User>): Int =
        withTransaction {
//        UserProfileTable.update({ UserProfileTable.id eq userProfile.id }) {
            UserTable.update({ UserTable.id eq postgresObject.id }) {
//            it[firstName] = userProfile.firstName
//                it[firstName] = postgresObject.data.firstName
//                it[name] = postgresObject.data.name
//            it[lastName] = userProfile.lastName
//            it[email] = userProfile.email
                it[email] = postgresObject.data.email
//            it[cognitoSub] = userProfile.cognitoSub
                it[password] = postgresObject.data.password
            }
        }
}