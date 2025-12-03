# ----------------------------------------------------------------------
# Build Stage: Uses Maven to compile and package the Spring Boot app
# ----------------------------------------------------------------------
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy the pom.xml and source code
COPY pom.xml .
COPY src /app/src

# Clean and package the application, skipping tests for faster build
RUN mvn clean package -DskipTests

# ----------------------------------------------------------------------
# Run Stage: Creates a small, secure environment for the compiled JAR
# ----------------------------------------------------------------------
# FIX: Replaced 'openjdk:17-jdk-slim' (which was causing the 'not found' error)
# with a stable, JRE-only slim version from Eclipse Temurin.
FROM eclipse-temurin:17-jre-focal
WORKDIR /app

# Copy the compiled JAR file from the build stage
COPY --from=build /app/target/*.jar app.jar

# Expose the application port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]