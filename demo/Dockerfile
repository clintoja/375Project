FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml ./
COPY src/ ./src/
RUN mvn -B package

FROM eclipse-temurin:17-jre
COPY --from=build /build/target/demo-*.jar /app/app.jar
WORKDIR /data
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
