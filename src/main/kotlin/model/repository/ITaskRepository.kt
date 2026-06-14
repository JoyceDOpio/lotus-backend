package com.eternalfairy.model.repository

import com.eternalfairy.model.data.Task
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface ITaskRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteTask(id: Uuid): Boolean

    suspend fun getTasksPerDay(date: LocalDate): List<Task>

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getTask(id: Uuid): Task?

    suspend fun getTasksWithoutDate(): List<Task>

    suspend fun getLastPriority(): Int?

    @OptIn(ExperimentalUuidApi::class)
    suspend fun insertTask(task: Task,)

    suspend fun updateTask(task: Task): Int
}