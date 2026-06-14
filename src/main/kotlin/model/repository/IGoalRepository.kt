package com.eternalfairy.model.repository

import com.eternalfairy.model.data.Goal
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IGoalRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteGoal(id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getGoal(id: Uuid): Goal?

    suspend fun insertGoal(goal: Goal)

    suspend fun updateGoal(goal: Goal): Int
}