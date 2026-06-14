package com.eternalfairy.model.data

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Day @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
//    // The created_at variable is stored as a timestamp with time zone, which is basically a string in the "YYYY-MM-DD HH:mm:ss.SSSS+HH:mm" format, e.g. "1990-01-31 12:15:58.0000+02:00"
//    @SerialName("created_at")
//    val createdAt: String? = null,
//    @SerialName("user_id")
//    val userId: String,
    // 2026-04-22
    val date: LocalDate,
    // 10:14:00+02 - this is stored with the local time zone
    @SerialName("active_time_start")
    val activeTimeStart: LocalTime,
    // 10:58:00+02 - this is stored with the local time zone
    @SerialName("active_time_end")
    val activeTimeEnd: LocalTime,
    // 10:14:00+02 - this is stored with the local time zone
    @SerialName("actual_active_time_start")
    val actualActiveTimeStart: LocalTime? = null,
    // 10:58:00+02 - this is stored with the local time zone
    @SerialName("actual_active_time_end")
    val actualActiveTimeEnd: LocalTime? = null,
//    val note: String? = null
)
