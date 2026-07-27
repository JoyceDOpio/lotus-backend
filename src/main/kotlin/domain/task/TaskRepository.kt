package domain.task

import db.TaskDAO
import db.TaskTable
import db.taskDaoToModel
import db.withTransaction
import kotlinx.datetime.LocalDate
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.core.max
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.jdbc.select
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class TaskRepository: ITaskRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun addTask(userIdValue: Uuid, task: Task): Unit = withTransaction {
        TaskDAO.new(task.id) {
            userId = userIdValue
            taskDate = task.date
            startTime = task.startTime
            endTime = task.endTime
            title = task.title
            description = task.description
            priority = task.priority
            pinned = task.pinned
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteTask(userId: Uuid, id: Uuid): Boolean = withTransaction {
        val rowsDeleted = TaskTable.deleteWhere {
            (TaskTable.userId eq userId) and (TaskTable.id eq id)
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun editTask(userId: Uuid, task: Task): Boolean = withTransaction {
        val rowsUpdated = TaskTable.update({ (TaskTable.userId eq userId) and (TaskTable.id eq task.id) }) {
            it[taskDate] = task.date
            it[startTime] = task.startTime
            it[endTime] = task.endTime
            it[title] = task.title
            it[description] = task.description
            it[priority] = task.priority
            it[pinned] = task.pinned
        }
        rowsUpdated == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getTasksPerDay(userId: Uuid, date: LocalDate): List<Task> = withTransaction {
        TaskDAO
            .find { (TaskTable.userId eq userId) and (TaskTable.taskDate eq date) }
            .map(::taskDaoToModel)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getTask(userId: Uuid, id: Uuid): Task? = withTransaction {
        TaskDAO
            .find { (TaskTable.userId eq userId) and (TaskTable.id eq id) }
            .limit(1)
            .map(::taskDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getTasksWithoutDate(userId: Uuid): List<Task> = withTransaction {
        TaskDAO
            .find { (TaskTable.userId eq userId) and (TaskTable.taskDate eq null) }
            .map(::taskDaoToModel)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getLastPriority(userId: Uuid): Int = withTransaction{
        var priority = 0
        val maxPriority = TaskTable.priority.max()

        TaskTable
            .select(maxPriority)
            .where { (TaskTable.userId eq userId)}
            .map { priority = it[maxPriority] ?: 0 }

        priority
    }
}