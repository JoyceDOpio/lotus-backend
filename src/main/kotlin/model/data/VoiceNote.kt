package com.eternalfairy.model.data

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class VoiceNote @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
//    @SerialName("created_at")
//    val createdAt: String? = null,
//    @SerialName("user_id")
//    val userId: String,
    val uri: String,
    val duration: Long,
    @SerialName("recorded_at")
    val recordedAt: Instant,
    @SerialName("activity_id")
    val activityId: Uuid
)
