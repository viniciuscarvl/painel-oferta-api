# syntax=docker/dockerfile:1

# ---- Etapa de build: compila, roda os testes de unidade e empacota o jar ----
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q -B dependency:go-offline
COPY src ./src
RUN mvn -q -B package

# ---- Etapa de execução: apenas a JRE e o jar ----
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN groupadd --system painel && useradd --system --gid painel --no-create-home painel
COPY --from=build /app/target/painel-oferta-api.jar app.jar
USER painel
EXPOSE 8080
ENV JAVA_OPTS="-XX:MaxRAMPercentage=75"
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.jar"]
