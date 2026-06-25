package com.eternalfairy.domain

import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class PostgresObject<T> @OptIn(ExperimentalUuidApi::class) constructor(
    val id: Uuid,
    val data: T
)