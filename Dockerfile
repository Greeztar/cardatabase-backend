# Stage 1: Build executable JAR with Gradle on Java 21
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY . .
RUN sed -i 's/\r$//' gradlew && chmod +x gradlew && ./gradlew bootJar --no-daemon

# Stage 2: Run on lightweight Java 21 JRE
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
VOLUME /tmp
EXPOSE 8080
COPY --from=build /app/build/libs/Cardatabase-0.0.1-SNAPSHOT.jar /app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
