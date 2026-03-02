FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY . .
RUN ./gradlew --no-daemon clean bootJar || true
EXPOSE 8080
CMD ["./gradlew", "--no-daemon", "bootRun"]
