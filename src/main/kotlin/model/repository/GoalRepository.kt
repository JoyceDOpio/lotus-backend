package com.eternalfairy.model.repository

import com.eternalfairy.db.DayTable
import com.eternalfairy.db.DayTable.activeTimeEnd
import com.eternalfairy.db.DayTable.activeTimeStart
import com.eternalfairy.db.DayTable.actualActiveTimeEnd
import com.eternalfairy.db.DayTable.dayDate
import com.eternalfairy.db.GoalDAO
import com.eternalfairy.db.GoalTable
import com.eternalfairy.db.goalDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.model.data.Goal
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class GoalRepository: IGoalRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteGoal(id: Uuid): Boolean = withTransaction{
        val rowsDeleted = GoalTable.deleteWhere {
            GoalTable.id eq id
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getGoal(id: Uuid): Goal? = withTransaction {
        GoalDAO
            .find { (GoalTable.id eq id) }
            .limit(1)
            .map(::goalDaoToModel)
            .firstOrNull()
    }

    override suspend fun insertGoal(goal: Goal): Unit = withTransaction {
        GoalDAO.new {
//            id = goal.id
//            createdAt = // TODO: insert timestamp with time zone
//            userId = // TODO: insert user id
            title = goal.title
            priority = goal.priority
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun updateGoal(goal: Goal) = withTransaction{
        GoalTable.update({ GoalTable.id eq goal.id }) {
            it[title] = goal.title
            it[priority] = goal.priority
        }
    }
}