package domain.userProfile

import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi

@Serializable
data class UserProfile @OptIn(ExperimentalUuidApi::class) constructor(
    var name: String
)