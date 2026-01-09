# Stage 1: Build the Java application
FROM maven:3.8.4-amazoncorretto-17 AS build
WORKDIR /app

# Copy only the pom.xml first to cache dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy the source code and build the JAR
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run the application
FROM amazoncorretto:17-alpine
WORKDIR /app

# Copy the compiled JAR from the build stage
COPY --from=build /app/target/*.jar app.jar

# Your Dockerfile says 8000, so ensure Spring Boot is on 8000
EXPOSE 8000

ENTRYPOINT ["java", "-jar", "app.jar"]