package domain.user

import com.eternalfairy.server.security.hashing.HashingService
import db.UserDAO
import db.UserTable
import db.userDaoToModel
import db.withTransaction
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.transactions.transaction
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class UserRepository (
    private val hashingService: HashingService
): IUserRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun addUser(user: User): Uuid
    {
        val insertedId = transaction {
            UserTable.insert {
                it[email] = user.email
                it[password] = user.password
                it[salt] = user.salt
            } get UserTable.id
        }

        return insertedId.value
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteUser(id: Uuid): Boolean = withTransaction {
        val rowsDeleted = UserTable.deleteWhere {
            UserTable.id eq id
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun editUser(id: Uuid, user: User): Int {
        val saltedHash = hashingService.generateSaltedHash(user.password)

        return withTransaction {
            UserTable.update({ UserTable.id eq id }) {
                it[email] = email
                it[password] = saltedHash.hash
                it[salt] = saltedHash.salt
            }
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getUser(email: String): User? = withTransaction {
        UserDAO
            .find { (UserTable.email eq email) }
            .limit(1)
            .map(::userDaoToModel)
            .firstOrNull()
    }
}