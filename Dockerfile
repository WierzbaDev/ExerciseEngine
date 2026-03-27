FROM maven:3.9-eclipse-temurin-21-alpine AS builder
WORKDIR /build
COPY . .
RUN mvn clean package -Dmaven.test.skip=true

FROM eclipse-temurin:21-jre-jammy
LABEL authors="WierzbaDev"

WORKDIR /app

RUN addgroup --system appgroup && adduser --system --ingroup appgroup appuser

COPY --from=builder /build/target/*.jar exercise-engine.jar

EXPOSE 8000

USER appuser

CMD ["java", "-jar", "exercise-engine.jar"]