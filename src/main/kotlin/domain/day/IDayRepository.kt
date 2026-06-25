package com.eternalfairy.domain.day

import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IDayRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteDay(id: Uuid): Boolean

    suspend fun getDay(date: LocalDate): Day?

    suspend fun insertDay(day: Day)

    suspend fun updateDay(day: Day): Int
}