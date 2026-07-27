package domain.activity

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Activity @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
    // 2026-04-22
    val date: LocalDate,
    // 10:14:00 - this is stored without the local time zone
    @SerialName("start_time")
    var startTime: LocalTime,
    @SerialName("end_time")
    var endTime: LocalTime? = null,
    var title: String,
    var note: String? = null,
    @SerialName("main_activity_id")
    val mainActivityId: Uuid? = null
)