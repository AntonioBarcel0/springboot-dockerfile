# 🚀 Spring Boot Task API

Una API REST sencilla construida con **Spring Boot**, dockerizada y desplegada en **Render**. Este proyecto demuestra el ciclo completo de desarrollo, containerización y despliegue en la nube.

## 📋 Características

- **Java 17/21** & **Spring Boot 3.x**
- **Maven** para gestión de dependencias
- **Docker** para containerización (Multi-stage build)
- **Render** para despliegue en la nube
- Endpoints RESTful para gestión de tareas

## 🛠️ Requisitos Previos

- Java JDK 17 o superior
- Docker Desktop
- Maven (opcional, incluye wrapper)

## 🚀 Ejecución Local

### Opción 1: Con Maven (Desarrollo)

1. Clona el repositorio:
   ```bash
   git clone https://github.com/TU_USUARIO/taskapi.git
   cd taskapi

### Ejecuta la aplicación:

./mvnw spring-boot:run

### Accede a la API:

URL: http://localhost:8080/api/tasks

## Opción 2: Con Docker (Producción)
### 1. Construye la imagen:
docker build -t taskapi:latest .
(Nota: Si estás en Mac M1/M2 y quieres desplegar, usa: docker build --platform linux/amd64 -t taskapi:latest .)

### 2. Ejecuta el contenedor:
docker run -p 8080:8080 taskapi:latest


## ☁️ Despliegue
La aplicación está desplegada públicamente en Render.

URL Base: https://taskapi-antonio.onrender.com

Endpoint Principal: /api/tasks

Health Check: /api/tasks/health
