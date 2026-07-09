# #FROM ubuntu:latest
# #LABEL authors="Joy"
# #
# #ENTRYPOINT ["top", "-b"]
#
# # Build stage: Using Gradle with JDK 21
# #FROM gradle:8.11-jdk21 AS build
# #FROM gradle:jdk26-corretto AS build
# FROM gradle:9-jdk26 AS build
#
# # Set working directory
# WORKDIR /app
#
# # Copy Gradle configuration files
# COPY gradle ./gradle
#
# # This is done before copying the source code to leverage Docker's layer caching
# COPY build.gradle.kts settings.gradle.kts gradle.properties ./
#
# # Copy the source code
# COPY src ./src
#
# # Build the application
# # The --no-daemon flag ensures Gradle doesn't start a background process
# RUN gradle installDist --no-daemon
# #RUN gradle build
#
# # Runtime stage: Corretto is a no-cost, production-ready distribution of the Open Java Development Kit (OpenJDK).
# FROM amazoncorretto
#
# # Set working directory
# WORKDIR /app
#
# # Copy the built application from the build stage
# COPY --from=build /app/build/install/ ./
#
# # Expose the port that Ktor will use (adjust according to your configuration)
# EXPOSE 8080
#
# # Define the port environment variable (can be used in your Ktor configuration)
# ENV PORT=8080
#
# # Command to run the application
# # CMD ["app/bin/app"]
# # CMD ["app/build"]
# ENTRYPOINT ["java","-jar","/app/lotus-backend.jar"]

# Stage 1: Cache Gradle dependencies
FROM gradle:latest AS cache
RUN mkdir -p /home/gradle/cache_home
ENV GRADLE_USER_HOME=/home/gradle/cache_home
COPY build.gradle.* gradle.properties settings.gradle.kts /home/gradle/app/
COPY gradle /home/gradle/app/gradle
WORKDIR /home/gradle/app
RUN gradle dependencies --no-daemon

# Stage 2: Build Application
FROM gradle:latest AS build
COPY --from=cache /home/gradle/cache_home /home/gradle/.gradle
COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src
# Build the fat JAR, Gradle also supports shadow
# and boot JAR by default.
RUN gradle buildFatJar --no-daemon

# Stage 3: Create the Runtime Image
FROM amazoncorretto:22 AS runtime
EXPOSE 8080
RUN mkdir /app
COPY --from=build /home/gradle/src/build/libs/*.jar /app/app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]

