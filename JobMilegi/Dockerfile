# ---------- STAGE 1: BUILD USING MAVEN ----------
FROM maven:3.9.9-eclipse-temurin-17 AS build

# Set working directory
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and build project
COPY src ./src
RUN mvn clean package -DskipTests


# ---------- STAGE 2: RUN USING OFFICIAL JDK ----------
FROM eclipse-temurin:17-jdk-jammy

# Set working directory
WORKDIR /app

# Copy built JAR from build stage
COPY --from=build /app/target/JobMilegi-0.0.1-SNAPSHOT.jar JobMilegi-0.0.1-SNAPSHOT.jar

# Expose port
EXPOSE 8000

# Run application with actual JAR name
ENTRYPOINT ["java", "-jar", "JobMilegi-0.0.1-SNAPSHOT.jar"]