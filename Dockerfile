FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:17.0.1-jdk-slim
WORKDIR /app
COPY --from=build /app/target/userManagement-0.0.1-SNAPSHOT.jar userManagement.jar
EXPOSE 8082
ENTRYPOINT ["java","-jar","userManagement.jar"]
