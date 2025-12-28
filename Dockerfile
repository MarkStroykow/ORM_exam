# Multi-stage Dockerfile for building and running the Spring Boot application
# Stage 1: Build the application
FROM maven:3.9.9-eclipse-temurin-22 AS builder

WORKDIR /app

# Copy pom and resolve dependencies first (leverages Docker layer caching)
COPY pom.xml ./
RUN mvn -q -e -B -DskipTests dependency:go-offline

# Copy the rest of the source code
COPY src ./src

# Build the application
RUN mvn -q -e -B -DskipTests clean package

# Stage 2: Create runtime image
FROM eclipse-temurin:22-jre

# Create non-root user
RUN useradd -ms /bin/bash appuser
USER appuser

WORKDIR /app

# Copy built jar from builder stage
# Adjust the JAR path if your artifactId/version changes
COPY --from=builder /app/target/*.jar /app/app.jar

# Expose the default Spring Boot port
EXPOSE 8080



# Default profile can be overridden by passing: -e SPRING_PROFILES_ACTIVE=dev
ENV SPRING_PROFILES_ACTIVE=dev

# JVM opts can be overridden at runtime: -e JAVA_OPTS="-Xms256m -Xmx512m"
ENV JAVA_OPTS=""

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar --spring.profiles.active=${SPRING_PROFILES_ACTIVE}"]
