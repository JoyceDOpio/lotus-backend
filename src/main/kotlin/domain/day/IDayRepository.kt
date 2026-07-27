package domain.day

import kotlinx.datetime.LocalDate
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

interface IDayRepository {
    @OptIn(ExperimentalUuidApi::class)
    suspend fun addDay(userIdValue: Uuid, day: Day)

    @OptIn(ExperimentalUuidApi::class)
    suspend fun deleteDay(userId: Uuid, id: Uuid): Boolean

    @OptIn(ExperimentalUuidApi::class)
    suspend fun editDay(userId: Uuid, day: Day): Int

    @OptIn(ExperimentalUuidApi::class)
    suspend fun getDay(userId: Uuid, date: LocalDate): Day?
}