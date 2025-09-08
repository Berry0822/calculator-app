FROM openjdk:17-jdk-slim
WORKDIR /app
COPY . .
RUN ./gradlew build --no-daemon
CMD ["java", "-cp", "build/libs/SCC-1.0-SNAPSHOT.jar", "com.example.app.App"]
