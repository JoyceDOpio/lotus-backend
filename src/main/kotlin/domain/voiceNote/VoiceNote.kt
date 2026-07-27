package domain.voiceNote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class VoiceNote @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
    val uri: String,
    val duration: Long,
    @SerialName("recorded_at")
    val recordedAt: Instant,
    @SerialName("activity_id")
    val activityId: Uuid
)