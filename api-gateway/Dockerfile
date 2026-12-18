# Etapa 1: Build con Maven + JDK 21
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR /app

# Copiamos pom.xml y el código fuente
COPY pom.xml .
COPY src ./src

# Compilamos el proyecto y generamos el JAR (sin tests para acelerar)
RUN mvn clean package -DskipTests

# Etapa 2: Runtime con JDK 21 Alpine
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app

# Copiamos el JAR generado desde la etapa build
COPY --from=build /app/target/gateway-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto donde corre el API Gateway (ejemplo 8080)
EXPOSE 8080

# Ejecutamos la app
ENTRYPOINT ["java", "-jar", "app.jar"]
