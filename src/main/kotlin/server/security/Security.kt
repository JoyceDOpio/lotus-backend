package server.security

import Config
import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.jwt.jwt
import io.ktor.server.config.getAs

fun Application.configureSecurity() {
    val config = environment.config.getAs<Config>()

    val jwtAudience = config.jwt.audience
    val jwtDomain = config.jwt.domain
    val jwtIssuer = config.jwt.issuer
    val jwtRealm = config.jwt.realm
    val jwtSecret = config.jwt.secret

    install (Authentication) {
        jwt ("auth-jwt") {
            realm = jwtRealm
            verifier(
                JWT
                    .require(Algorithm.HMAC256(jwtSecret))
                    .withAudience(jwtAudience)
                    .withIssuer(jwtDomain)
                    .build()
            )
            validate { credential ->
                if (credential.payload.audience.contains(jwtAudience)) JWTPrincipal(credential.payload) else null
            }
        }
    }
}