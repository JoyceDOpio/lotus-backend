package domain.goal

import db.GoalDAO
import db.GoalTable
import db.goalDaoToModel
import db.withTransaction
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.core.max
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.select
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class GoalRepository: IGoalRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun addGoal(userIdValue: Uuid, goal: Goal): Unit = withTransaction {
        GoalDAO.new(goal.id) {
            userId = userIdValue
            title = goal.title
            priority = goal.priority
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteGoal(userId: Uuid, id: Uuid): Boolean = withTransaction {
        val rowsDeleted = GoalTable.deleteWhere {
            (GoalTable.userId eq userId) and (GoalTable.id eq id)
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun editGoal(userId: Uuid, goal: Goal) = withTransaction {
        GoalTable.update({ (GoalTable.userId eq userId) and (GoalTable.id eq goal.id) }) {
            it[title] = goal.title
            it[priority] = goal.priority
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getGoal(userId: Uuid, id: Uuid): Goal? = withTransaction {
        GoalDAO
            .find { (GoalTable.userId eq userId) and (GoalTable.id eq id) }
            .limit(1)
            .map(::goalDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getGoals(userId: Uuid): List<Goal> = withTransaction {
        GoalDAO
            .find { GoalTable.userId eq userId }
            .map(::goalDaoToModel)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getLastPriority(userId: Uuid): Int = withTransaction {
        var priority = 0
        val maxPriority = GoalTable.priority.max()

        GoalTable
            .select(maxPriority)
            .where { (GoalTable.userId eq userId)}
            .map { priority = it[maxPriority] ?: 0 }

        priority
    }
}