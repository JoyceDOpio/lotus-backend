package com.eternalfairy.domain.activity

import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Activity @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
//    @SerialName("created_at")
//    val createdAt: String? = null,
//    @SerialName("user_id")
//    val userId: String,
    // 2026-04-22
    val date: LocalDate,
    // 10:14:00+02 - this is stored with the local time zone
    @SerialName("start_time")
    var startTime: LocalTime,
    @SerialName("end_time")
    var endTime: LocalTime? = null,
    var title: String,
    var note: String? = null,
    @SerialName("main_activity_id")
    val mainActivityId: Uuid? = null
)