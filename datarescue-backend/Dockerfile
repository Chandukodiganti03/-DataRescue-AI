FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN for i in 1 2 3 4 5; do \
    mvn -B clean package -DskipTests && exit 0; \
    echo "Maven download failed. Retrying in 20 seconds..."; \
    sleep 20; \
    done; exit 1

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 10000
ENTRYPOINT ["java","-jar","app.jar"]
