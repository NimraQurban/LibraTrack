
FROM maven:3.9.9-eclipse-temurin-21

WORKDIR /app

COPY pom.xml .
COPY config ./config
COPY src ./src

RUN mvn clean verify

CMD ["mvn", "test"]
