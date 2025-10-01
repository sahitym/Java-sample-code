FROM maven:3.8.4-openjdk-17-slim AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests clean package

FROM eclipse-temurin:17-jre
WORKDIR /app
# after build stage
COPY --from=build /app/target/sonarqube-maven-example-1.0-SNAPSHOT.jar app.jar
EXPOSE 8009
ENTRYPOINT ["java","-jar","/app/app.jar"]
