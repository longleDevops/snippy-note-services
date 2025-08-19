# Use official OpenJDK 11 image
FROM openjdk:11-jdk-slim

# Set working directory
WORKDIR /app

# Copy jar
COPY snippy-note-services-service/target/snippy-note-services-*.jar app.jar

# Expose port (same as your Helm chart service)
EXPOSE 8081

# Run the jar
ENTRYPOINT ["java","-jar","app.jar"]
