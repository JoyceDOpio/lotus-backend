package com.eternalfairy.server.routes

import com.eternalfairy.auth.token.TokenConfig
import com.eternalfairy.domain.user.IUserRepository
import com.eternalfairy.domain.user.User
import com.eternalfairy.domain.userProfile.IUserProfileRepository
import com.eternalfairy.domain.userProfile.UserProfile
import com.eternalfairy.server.security.hashing.HashingService
import com.eternalfairy.server.security.hashing.SaltedHash
import com.eternalfairy.server.security.token.TokenClaim
import com.eternalfairy.server.security.token.TokenService
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi

@Serializable
data class SignUpRequest(
    val name: String,
    val email: String,
    val password: String
)

@Serializable
data class LogInRequest(
    val email: String,
    val password: String
)

@Serializable
data class AuthResponse(
    val token: String
)

fun Route.authenticate() {
    authenticate {
        get("authenticate") {
            call.respond(HttpStatusCode.OK)
        }
    }
}

fun Route.getSecretInfo() {
    authenticate {
        get("secret") {
            val principal = call.principal<JWTPrincipal>()
            val userId = principal?.getClaim("userId", String::class)
            call.respond(HttpStatusCode.OK, "Your user ID is $userId")
        }
    }
}

@OptIn(ExperimentalUuidApi::class)
fun Route.signIn(
    hashingService: HashingService,
    userRepository: IUserRepository,
    tokenService: TokenService,
    tokenConfig: TokenConfig
) {
    post("/signin") {
        val request = call.receive<LogInRequest>()

        if (request == null) {
            call.respond(HttpStatusCode.BadRequest)
            return@post
        }

        // TODO: Add request validation

        val user = userRepository.getUser(request.email)
        if (user == null) {
            call.respond(HttpStatusCode.Conflict, "Incorrect email or password")
            return@post
        }

        val isPasswordValid = hashingService.verify(
            value = request.password,
            saltedHash = SaltedHash(
                hash = user.data.password,
                salt = user.data.salt
            )
        )

        if (!isPasswordValid) {
            call.respond(HttpStatusCode.Conflict, "Incorrect email or password")
            return@post
        }

        val token = tokenService.generateToken(
            config = tokenConfig,
            TokenClaim(
                name = "userId",
                value = user.id.toString()
            )
        )

        call.respond(
            status = HttpStatusCode.OK,
            message = AuthResponse(
                token = token
            )
        )
    }
}

@OptIn(ExperimentalUuidApi::class)
fun Route.signUp(
    hashingService: HashingService,
    userRepository: IUserRepository,
    userProfileRepository: IUserProfileRepository,
) {
    post("/signup") {
        val request = call.receive<SignUpRequest>()

        if (request == null) {
            call.respond(HttpStatusCode.BadRequest)
            return@post
        }

        // TODO: Add request validation

        val saltedHash = hashingService.generateSaltedHash(request.password)
        val user = User(
            email = request.email,
            password = saltedHash.hash,
            salt = saltedHash.salt
        )

        val userId = userRepository.insertUser(user)
        userId?.let {
            userProfileRepository.insertUserProfile(
                UserProfile(
                    id = userId,
                    name = request.name
                )
            )
        } ?: run {
            call.respond(HttpStatusCode.Conflict)
            return@post
        }

        call.respond(HttpStatusCode.OK)
//        return@post
    }
}