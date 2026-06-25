package com.eternalfairy.domain.user

import kotlinx.serialization.Serializable

@Serializable
data class User(
//    val name: String,
    val email: String,
    val password: String,
    val salt: String
)