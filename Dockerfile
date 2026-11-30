FROM gradle:8.14.3-jdk21 AS build
WORKDIR /app
COPY . .
RUN gradle --no-daemon bootWar

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/build/libs/discografia-1.war /app/discografia-1.war
USER 10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/discografia-1.war"]