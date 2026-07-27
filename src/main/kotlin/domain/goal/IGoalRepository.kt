package domain.goal

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IGoalRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun addGoal(userIdValue: Uuid, goal: Goal)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteGoal(userId: Uuid, id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun editGoal(userId: Uuid, goal: Goal): Int

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getGoal(userId: Uuid, id: Uuid): Goal?

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getGoals(userId: Uuid): List<Goal>

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getLastPriority(userId: Uuid): Int
}