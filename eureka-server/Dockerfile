FROM maven:3.9.5-eclipse-temurin-17 AS build
WORKDIR /build

COPY pom.xml .
COPY eureka-server/pom.xml ./eureka-server/
COPY api-gateway/pom.xml ./api-gateway/
COPY login-service/pom.xml ./login-service/
COPY employee-service/pom.xml ./employee-service/
COPY access-control-service/pom.xml ./access-control-service/
COPY alert-service/pom.xml ./alert-service/
COPY report-service/pom.xml ./report-service/

COPY eureka-server/src ./eureka-server/src

RUN mvn clean package -pl eureka-server -am -DskipTests

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /build/eureka-server/target/*.jar app.jar
EXPOSE 8761
HEALTHCHECK --interval=30s --timeout=10s --retries=10 --start-period=60s \
  CMD wget --no-verbose --tries=1 --spider http://localhost:8761/actuator/health || exit 1
ENTRYPOINT ["java", "-jar", "app.jar"]