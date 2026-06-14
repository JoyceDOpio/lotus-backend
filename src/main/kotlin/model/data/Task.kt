package com.eternalfairy.model.data

import io.ktor.resources.Resource
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
//@Resource("/tasks")
data class Task @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
//    @SerialName("created_at")
//    val createdAt: String? = null,
//    @SerialName("user_id")
//    val userId: String,
    // 2026-04-22
    val date: LocalDate? = null,
    @SerialName("start_time")
    // 10:14:00+02 - this is stored with the local time zone
    var startTime: LocalTime? = null,
    @SerialName("end_time")
    // 10:58:00+02
    var endTime: LocalTime? = null,
    var title: String,
    var description: String? = null,
    var priority: Int? = null,
    val pinned: Boolean = false
)