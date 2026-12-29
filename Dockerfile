# 1. stopnja: gradnja z Mavenom
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /src
COPY . .
RUN mvn -B -q clean package -DskipTests

# 2. stopnja: izvajanje
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /src/servis-api/target/quarkus-app ./
EXPOSE 8082
CMD ["java", "-jar", "quarkus-run.jar"]
