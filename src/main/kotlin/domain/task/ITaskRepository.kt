package domain.task

import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface ITaskRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun addTask(userIdValue: Uuid, task: Task)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteTask(userId: Uuid, id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun editTask(userId: Uuid, task: Task): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getTasksPerDay(userId: Uuid, date: LocalDate): List<Task>

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getTask(userId: Uuid, id: Uuid): Task?

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getTasksWithoutDate(userId: Uuid): List<Task>

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getLastPriority(userId: Uuid): Int
}