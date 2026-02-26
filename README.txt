# Mercatix – Plataforma de Microservicios (Java / Spring Boot)

Mercatix es una plataforma de ejemplo desarrollada con Java y Spring Boot.  
El sistema está formado por varios servicios independientes que se comunican entre sí vía HTTP, usando **OpenFeign**, y se 
ejecutan en contenedores Docker con **PostgreSQL** como base de datos. 
Comunicación síncrona y asíncrona, seguridad con JWT, mensajería con Kafka, contenedores Docker y preparación para despliegue en Kubernetes.
Microservicios · Spring Boot 3 · Java 21 · PostgreSQL · Kafka · Docker · Gateway · JWT

Arquitectura de Mercatix

Mercatix está compuesto por 5 microservicios:

1️. auth-service

Login

Generación de tokens JWT

Cifrado de contraseñas con BCrypt

Importante:
→ Este servicio NO crea usuarios en la base de datos.
→ Primero debes crear el usuario en user-service y luego puedes hacer el login.

2. user-service

Gestión CRUD de usuarios

PostgreSQL como base de datos

Validación a nivel DTO

3️. order-service

Creación y consulta de pedidos

Persistencia PostgreSQL

Comunicación con user-service mediante Feign

Resiliencia con Resilience4j

Publica eventos Kafka (OrderCreatedEvent) al topic orders.created

4️. notification-service

Consumidor Kafka

Escucha el topic orders.created

Actúa cuando se crea un pedido

5️. gateway-service

API Gateway con Spring Cloud Gateway

Entrada única de peticiones

Validación centralizada de JWT

Rutas:

/api/auth/**

/api/users/**

/api/orders/**


---- Bases de datos

Cada microservicio tiene su propia base:

usersdb → usada por user-service

ordersdb → usada por order-service

Ambas en PostgreSQL y levantadas por Docker.

- Tecnologías
Backend

Java 21

Spring Boot 3.5.x

Spring Web

Spring Data JPA

Spring Validation

Spring Cloud OpenFeign

Spring Cloud Gateway

Resilience4j (Retry, CircuitBreaker)

Spring Kafka

Infraestructura

Docker

Docker Compose

PostgreSQL 16

Kafka (Bitnami Kafka single-node)

Seguridad

JWT

BCrypt

--- Ejecución con Docker Compose
1. Construir los JARs

Desde el directorio raíz mercatix-platform:

cd mercatix-auth-service
mvnw.cmd clean package

cd ../mercatix-user-service
mvnw.cmd clean package

cd ../mercatix-order-service
mvnw.cmd clean package

cd ../mercatix-gateway-service
mvnw.cmd clean package

cd ../mercatix-notification-service
mvnw.cmd clean package

2. Levantar toda la plataforma
cd ..
docker compose up --build
Puertos principales
Servicio	Puerto
gateway-service	8085
auth-service	8080
Kafka	9092
usersdb (Postgres)	5433
ordersdb (Postgres)	5434

----Flujo de Autenticación JWT

1. Crear usuario en user-service (ANTES DEL LOGIN)
POST http://localhost:8081/users
Content-Type: application/json

{
  "email": "carmen@example.com",
  "password": "123456",
  "name": "Carmen"
}

2. Hacer login en auth-service (obtiene token)
POST http://localhost:8085/api/auth/login
Content-Type: application/json

{
  "email": "carmen@example.com",
  "password": "123456"
}

Respuesta:

"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."

3. Usar el token para crear un pedido
POST http://localhost:8085/api/orders
Authorization: Bearer <JWT>
Content-Type: application/json

{
  "userId": 1,
  "amount": 99.99,
  "description": "Primer pedido con Kafka"
}
----- Kafka — Flujo de Eventos

Cuando creas un pedido:

order-service guarda el pedido en Postgres

Publica el evento en Kafka (topic: orders.created)

notification-service lo consume

Ver logs:

docker logs mercatix-notification-service

Ejemplo esperado:

[Notification] Nuevo pedido creado. orderId=1, userId=1, amount=99.99
