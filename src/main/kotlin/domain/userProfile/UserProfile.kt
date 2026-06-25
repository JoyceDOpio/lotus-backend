package com.eternalfairy.domain.userProfile

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class UserProfile @OptIn(ExperimentalUuidApi::class) constructor(
//data class UserProfile constructor(
    val id: Uuid,
//    @SerialName("first_name")
//    var firstName: String,
//    @SerialName("last_name")
//    var lastName: String,
    var name: String,
//    var email: String,
//    @SerialName("cognito_sub")
//    var cognitoSub: String
)