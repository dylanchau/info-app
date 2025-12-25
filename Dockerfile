# build stage

FROM maven:3.9.9-eclipse-temurin-21 as build

WORKDIR /app

COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY src ./src

RUN mvn -B clean install -DskipTests

# run stage

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/target/info-app.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]