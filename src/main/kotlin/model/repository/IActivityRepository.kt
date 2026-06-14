package com.eternalfairy.model.repository

import com.eternalfairy.model.data.Activity
import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IActivityRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteActivity(id: Uuid): Boolean

    suspend fun getActivitiesPerDay(date: LocalDate): List<Activity>

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getActivity(id: Uuid): Activity?

    suspend fun insertActivity(activity: Activity)

    suspend fun updateActivity(activity: Activity): Int
}