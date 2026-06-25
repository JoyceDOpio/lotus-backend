package com.eternalfairy.server.security.token

import com.eternalfairy.auth.token.TokenConfig

interface TokenService {
    fun generateToken(
        config: TokenConfig,
        vararg claims: TokenClaim
    ): String
}