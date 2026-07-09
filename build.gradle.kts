plugins {
    alias(libs.plugins.kotlin.jvm)
//    alias(ktorLibs.plugins.ktor)
    alias(libs.plugins.kotlin.serialization)
    id("io.ktor.plugin") version "3.5.1"
}

group = "com.eternalfairy"
version = "1.0.0-SNAPSHOT"

application {
    mainClass = "io.ktor.server.netty.EngineMain"
}

kotlin {
    jvmToolchain(21)
}
dependencies {
    implementation(ktorLibs.client.apache)

    implementation(ktorLibs.client.core)
//    implementation("io.ktor:ktor-client-core")
    implementation(ktorLibs.serialization.kotlinx.json)
    implementation(ktorLibs.server.auth)
    implementation(ktorLibs.server.auth.jwt)
    implementation(ktorLibs.server.config.yaml)
    implementation(ktorLibs.server.contentNegotiation)
//    implementation("io.ktor:ktor-client-content-negotiation")
    implementation(ktorLibs.server.core)
//    implementation("io.ktor:ktor-server-core")
    implementation(ktorLibs.server.csrf)
    implementation(ktorLibs.server.httpRedirect)
    implementation(ktorLibs.server.netty)
    implementation(ktorLibs.server.requestValidation)
    implementation(ktorLibs.server.resources)
    implementation(ktorLibs.server.sessions)
    implementation(libs.exposed.core)
    implementation(libs.exposed.r2dbc)
    implementation(libs.flaxoos.ktor.server.rateLimiting)
    implementation(libs.h2database.h2)
    implementation(libs.h2database.r2dbc)
    implementation(libs.logback.classic)
    implementation(libs.postgresql)

    testImplementation(kotlin("test"))
    testImplementation(ktorLibs.server.testHost)
//    testImplementation("io.ktor:ktor-server-test-host")

    implementation(ktorLibs.server.di)
//    implementation("io.ktor:ktor-server-di")
    testImplementation(ktorLibs.client.contentNegotiation)
//    testImplementation("io.ktor:ktor-client-content-negotiation")

    implementation(libs.exposed.jdbc)
    implementation(libs.exposed.dao)
    implementation(libs.exposed.kotlin.datetime)

//    implementation(awssdk.services.s3)
//    implementation(awssdk.services.cognitoidentityprovider)
//    implementation(awssdk.services.amplify)

//    implementation("io.ktor:ktor-server-auth")
//    implementation("io.ktor:ktor-server-auth-jwt")
}

ktor {
    fatJar {
        archiveFileName.set("fat.jar")
    }
}
