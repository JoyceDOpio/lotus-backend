package com.eternalfairy.model.repository

import com.eternalfairy.db.ActivityDAO
import com.eternalfairy.db.ActivityTable
import com.eternalfairy.db.TaskTable
import com.eternalfairy.db.TaskTable.description
import com.eternalfairy.db.TaskTable.endTime
import com.eternalfairy.db.TaskTable.pinned
import com.eternalfairy.db.TaskTable.priority
import com.eternalfairy.db.TaskTable.startTime
import com.eternalfairy.db.TaskTable.taskDate
import com.eternalfairy.db.TaskTable.title
import com.eternalfairy.db.activityDaoToModel
import com.eternalfairy.db.withTransaction
import com.eternalfairy.model.data.Activity
import kotlinx.datetime.LocalDate
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class ActivityRepository: IActivityRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteActivity(id: Uuid): Boolean = withTransaction {
        val rowsDeleted = ActivityTable.deleteWhere {
            ActivityTable.id eq id
        }
        rowsDeleted == 1
    }

    override suspend fun getActivitiesPerDay(date: LocalDate): List<Activity> = withTransaction {
        ActivityDAO
            .find { (ActivityTable.activityDate eq date) }
            .map(::activityDaoToModel)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getActivity(id: Uuid): Activity? = withTransaction {
        ActivityDAO
            .find { (ActivityTable.id eq id) }
            .limit(1)
            .map(::activityDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun insertActivity(activity: Activity): Unit = withTransaction {
        ActivityDAO.new {
//            id = activity.id
//            createdAt = // TODO: insert timestamp with time zone
//            userId = // TODO: insert user id
            activityDate = activity.date
            startTime = activity.startTime
            endTime = activity.endTime
            title = activity.title
            note = activity.note
            mainActivityId = activity.mainActivityId
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun updateActivity(activity: Activity) = withTransaction{
        ActivityTable.update({ ActivityTable.id eq activity.id }) {
            it[activityDate] = activity.date
            it[startTime] = activity.startTime
            it[endTime] = activity.endTime
            it[title] = activity.title
            it[note] = activity.note
            it[mainActivityId] = activity.mainActivityId
        }
    }
}