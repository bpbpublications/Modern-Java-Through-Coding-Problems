# Use Java 17 base image
FROM eclipse-temurin:17-jdk-alpine

# Set working directory in container
WORKDIR /app

# Copy JAR into container
COPY target/Chapter12_LiveCricketMatchAnalytics-FatJar.jar app.jar

# Expose port used by Jetty or your app
EXPOSE 8080

# Command to run JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
