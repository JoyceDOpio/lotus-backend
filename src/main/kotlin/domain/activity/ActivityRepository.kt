package domain.activity

import db.ActivityDAO
import db.ActivityTable
import db.activityDaoToModel
import db.withTransaction
import kotlinx.datetime.LocalDate
import org.jetbrains.exposed.v1.core.and
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.core.neq
import org.jetbrains.exposed.v1.jdbc.deleteWhere
import org.jetbrains.exposed.v1.r2dbc.update
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class ActivityRepository: IActivityRepository {
    @OptIn(ExperimentalUuidApi::class)
    override suspend fun addActivity(userIdValue: Uuid, activity: Activity): Unit = withTransaction {
        ActivityDAO.new(activity.id) {
            userId = userIdValue
            activityDate = activity.date
            startTime = activity.startTime
            endTime = activity.endTime
            title = activity.title
            note = activity.note
            mainActivityId = activity.mainActivityId
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun deleteActivity(userId: Uuid, id: Uuid): Boolean = withTransaction {
        val rowsDeleted = ActivityTable.deleteWhere {
            (ActivityTable.userId eq userId) and (ActivityTable.id eq id)
        }
        rowsDeleted == 1
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun editActivity(userId: Uuid, activity: Activity) = withTransaction {
        ActivityTable.update({ (ActivityTable.userId eq userId) and (ActivityTable.id eq activity.id) }) {
            it[activityDate] = activity.date
            it[startTime] = activity.startTime
            it[endTime] = activity.endTime
            it[title] = activity.title
            it[note] = activity.note
            it[mainActivityId] = activity.mainActivityId
        }
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getActivitiesPerDay(userId: Uuid, date: LocalDate): List<Activity> = withTransaction {
        ActivityDAO
            .find { (ActivityTable.userId eq userId) and (ActivityTable.activityDate eq date) }
            .map(::activityDaoToModel)
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getActivity(userId: Uuid, id: Uuid): Activity? = withTransaction {
        ActivityDAO
            .find { (ActivityTable.userId eq userId) and (ActivityTable.id eq id) }
            .limit(1)
            .map(::activityDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getRecordedActivityMain(userId: Uuid): Activity? = withTransaction {
        ActivityDAO
            .find { (ActivityTable.userId eq userId) and (ActivityTable.endTime eq null) and (ActivityTable.mainActivityId eq null) }
            .limit(1)
            .map(::activityDaoToModel)
            .firstOrNull()
    }

    @OptIn(ExperimentalUuidApi::class)
    override suspend fun getRecordedActivitySub(userId: Uuid): Activity? = withTransaction {
        ActivityDAO
            .find { (ActivityTable.userId eq userId) and (ActivityTable.endTime eq null) and (ActivityTable.mainActivityId neq null) }
            .limit(1)
            .map(::activityDaoToModel)
            .firstOrNull()
    }
}