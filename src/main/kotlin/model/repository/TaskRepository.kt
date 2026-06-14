package com.eternalfairy.model.repository

import com.eternalfairy.db.TaskDAO
import com.eternalfairy.db.TaskTable
import com.eternalfairy.db.taskDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.model.data.Task
import kotlinx.datetime.LocalDate
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.dao.UuidEntity
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class TaskRepository: ITaskRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteTask(id: Uuid): Boolean = withTransaction {
        val rowsDeleted = TaskTable.deleteWhere {
            TaskTable.id eq id
        }
        rowsDeleted == 1
    }

    override suspend fun getTasksPerDay(date: LocalDate): List<Task> = withTransaction {
        TaskDAO
            .find { (TaskTable.taskDate eq date) }
            .map(::taskDaoToModel)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getTask(id: Uuid): Task? = withTransaction {
        TaskDAO
            .find { (TaskTable.id eq id) }
            .limit(1)
            .map(::taskDaoToModel)
            .firstOrNull()
    }

    override suspend fun getTasksWithoutDate(): List<Task> = withTransaction {
        TaskDAO
            .find { (TaskTable.taskDate eq null) }
            .map(::taskDaoToModel)
    }

    override suspend fun getLastPriority(): Int? {
        // select max(priority) from tasks
        TODO("Not yet implemented")
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun insertTask(task: Task): Unit = withTransaction {
        TaskDAO.new {
//            id = task.id
//            createdAt = // TODO: insert timestamp with time zone
//            userId =  userId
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
    override suspend fun updateTask(task: Task) = withTransaction{
        TaskTable.update({ TaskTable.id eq task.id }) {
            it[taskDate] = task.date
            it[startTime] = task.startTime
            it[endTime] = task.endTime
            it[title] = task.title
            it[description] = task.description
            it[priority] = task.priority
            it[pinned] = task.pinned
        }
    }
}