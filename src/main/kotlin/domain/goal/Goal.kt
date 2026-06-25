package com.eternalfairy.domain.goal

import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class Goal @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
//    @SerialName("created_at")
//    val createdAt: String? = null,
//    @SerialName("user_id")
//    val userId: String,
    var title: String,
    var priority: Int? = null
)