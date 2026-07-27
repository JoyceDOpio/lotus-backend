package domain.activity

import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IActivityRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun addActivity(userIdValue: Uuid, activity: Activity)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteActivity(userId: Uuid, id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun editActivity(userId: Uuid, activity: Activity): Int

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getActivitiesPerDay(userId: Uuid, date: LocalDate): List<Activity>

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getActivity(userId: Uuid, id: Uuid): Activity?

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getRecordedActivityMain(userId: Uuid): Activity?

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getRecordedActivitySub(userId: Uuid): Activity?
}