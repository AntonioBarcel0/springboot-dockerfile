# Etapa 1: Build - Usamos una imagen de Maven con Java 21 para compilar
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copiamos los archivos de configuración de Maven
COPY pom.xml .
COPY src ./src

# Compilamos el proyecto y creamos el JAR (saltando los tests para ir más rápido)
RUN mvn clean package -DskipTests

# Etapa 2: Run - Usamos una imagen ligera de Java para ejecutar
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copiamos el JAR generado en la etapa anterior
COPY --from=build /app/target/*.jar app.jar

# Exponemos el puerto 8080
EXPOSE 8080

# Comando para arrancar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
