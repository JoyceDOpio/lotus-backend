package domain.task

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Task @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
    // 2026-04-22
    val date: LocalDate? = null,
    @SerialName("start_time")
    // 10:14:00 - this is stored without the local time zone
    var startTime: LocalTime? = null,
    @SerialName("end_time")
    // 10:58:00
    var endTime: LocalTime? = null,
    var title: String,
    var description: String? = null,
    var priority: Int? = null,
    val pinned: Boolean = false
)