# Use lightweight Java 17 runtime
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Copy the JAR file (dynamic name handled via wildcard)
COPY build/libs/*.jar app.jar

# Expose application port (default Spring Boot)
EXPOSE 8085

# Run the application
ENTRYPOINT ["sh", "-c", "java -jar app.jar --spring.profiles.active=${SPRING_PROFILES_ACTIVE}"]

#./gradlew clean build
#docker build -t demo-app:101 .
#docker run -p 8085:8085 -e SPRING_PROFILES_ACTIVE=k8s demo-app:latest

#docker run -p 8085:8085 \
 #-e SPRING_PROFILES_ACTIVE=k8s \
 #-e DB_URL=jdbc:oracle:thin:@host.docker.internal:31521/XEPDB1 \
 #-e DB_USERNAME=your_user \
 #-e DB_PASSWORD=your_pass \
 #demo-app:101