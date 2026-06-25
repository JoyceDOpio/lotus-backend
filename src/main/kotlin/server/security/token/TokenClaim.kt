package com.eternalfairy.server.security.token

data class TokenClaim(
    val name: String,
    val value: String
)