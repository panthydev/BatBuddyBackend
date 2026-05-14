# Use a base image with Java 17
FROM eclipse-temurin:17-jre-alpine

# Set the working directory inside the container
WORKDIR /app

# Copy the compiled JAR file from your target directory into the container
# You'll need to build your Spring Boot application first to generate this JAR.
# For Maven, run 'mvn clean package'. For Gradle, run 'gradle bootJar'.
# Replace 'BatBuddyBackend-0.0.1-SNAPSHOT.jar' with your actual JAR file name.
COPY build/libs/BatBuddyBackend-0.0.1-SNAPSHOT.jar app.jar

# Expose the port that your Spring Boot application runs on (default is 8080)
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]