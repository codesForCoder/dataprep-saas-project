# ---------- build stage ----------
FROM maven:3.9-eclipse-temurin-21 AS builder

WORKDIR /build

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# ---------- runtime stage ----------
FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

COPY --from=builder /build/target/*.jar app.jar

# ADD https://github.com/open-telemetry/opentelemetry-java-instrumentation/releases/latest/download/opentelemetry-javaagent.jar otel.jar

# CMD ["java","-javaagent:otel.jar","-Dotel.service.name=gateway-app","-Dotel.exporter.otlp.endpoint=http://jaeger:4318","-Dotel.exporter.otlp.protocol=http/protobuf","-jar","app.jar"]

CMD ["java","-jar","app.jar"]