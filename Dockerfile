FROM --platform=$BUILDPLATFORM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src src
RUN mvn -B -ntp clean verify

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/transfer-time.jar .
USER 10001
ENTRYPOINT ["java", "-jar", "transfer-time.jar"]
