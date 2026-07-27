package domain.day

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Day @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
    // 2026-04-22
    val date: LocalDate,
    // 10:14:00 - this is stored without the local time zone
    @SerialName("active_time_start")
    val activeTimeStart: LocalTime,
    // 10:58:00
    @SerialName("active_time_end")
    val activeTimeEnd: LocalTime,
    // 10:14:00
    @SerialName("actual_active_time_start")
    val actualActiveTimeStart: LocalTime? = null,
    // 10:58:00
    @SerialName("actual_active_time_end")
    val actualActiveTimeEnd: LocalTime? = null,
)