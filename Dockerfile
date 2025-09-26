#ETAPA 1: Build con Gradle 8.14.2 y JDK 17 (Compilacion)
FROM gradle:8.14.3-jdk17 AS build
COPY --chown=gradle:gradle . /app
WORKDIR /app
RUN gradle bootJar --no-daemon

# ETAPA 2: Runtime con JDK 17 (Ejecución)
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=build /app/build/libs/*.jar platzi.play.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "platzi_play.jar"]