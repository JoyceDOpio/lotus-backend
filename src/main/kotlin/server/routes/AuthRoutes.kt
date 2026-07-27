package server.routes

import server.security.token.TokenConfig
import domain.user.IUserRepository
import domain.user.User
import domain.userProfile.IUserProfileRepository
import domain.userProfile.UserProfile
import com.eternalfairy.server.security.hashing.HashingService
import com.eternalfairy.server.security.hashing.SaltedHash
import server.security.token.TokenClaim
import server.security.token.TokenService
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import kotlinx.serialization.Serializable
import org.apache.commons.codec.digest.DigestUtils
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

@OptIn(ExperimentalUuidApi::class)
suspend fun Application.authRoutes() {
    val hashingService = dependencies.resolve<HashingService>()
    val tokenService = dependencies.resolve<TokenService>()
    val tokenConfig = dependencies.resolve<TokenConfig>()
    val userRepository = dependencies.resolve<IUserRepository>()
    val userProfileRepository = dependencies.resolve<IUserProfileRepository>()

    routing {
        authenticate("auth-jwt") {
            get("authenticate") {
                call.respond(HttpStatusCode.OK)
            }
        }

        authenticate("auth-jwt") {
            get("secret") {
                val principal = call.principal<JWTPrincipal>()
                val userId = principal?.getClaim("userId", String::class)
                call.respond(HttpStatusCode.OK, "Your user ID is $userId")
            }
        }

        post("/login") {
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

            println("user: $user")
            println("request: $request")
            println("salted password: ${DigestUtils.sha256Hex(user.salt + request.password)}")
            println("salted email: ${DigestUtils.sha256Hex(user.salt + request.email)}")

            val isPasswordValid = hashingService.verify(
                value = request.password,
                saltedHash = SaltedHash(
                    hash = user.password,
                    salt = user.salt
                )
            )

            println("isPasswordValid: $isPasswordValid")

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

        post("/signup") {
            val request = call.receive<SignUpRequest>()

            if (request == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            // TODO: Add request validation
            println("request: $request")

            val saltedHash = hashingService.generateSaltedHash(request.password)

            val user = User(
                email = request.email,
                password = saltedHash.hash,
                salt = saltedHash.salt
            )

            val userId = userRepository.addUser(user)

            userId?.let {
                userProfileRepository.addUserProfile(
                    id = userId,
                    UserProfile(
                        name = request.name
                    )
                )
            } ?: run {
                call.respond(HttpStatusCode.Conflict)
                return@post
            }

            call.respond(HttpStatusCode.OK)
        }
    }
}