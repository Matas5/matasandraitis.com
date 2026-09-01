
FROM maven:4.0.0-rc-5-ibm-semeru-25-noble AS build

WORKDIR /app

COPY src ./src
COPY pom.xml .
RUN mvn clean package


WORKDIR /app


FROM openjdk:25-rc-jdk
COPY --from=build /app/target/Uptime_Monitoring.jar app.jar

RUN mkdir -p /app/data

ENV HMAC_SECRET=""

ENTRYPOINT ["java", "-jar", "app.jar"]
CMD ["5000"]