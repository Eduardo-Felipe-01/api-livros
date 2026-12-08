# API REST de Livros (Spring Boot + Docker)

API RESTful desenvolvida em Java 21 e Spring Boot (Controller, Service, Repository), com persistencia em PostgreSQL, testes unitarios (JUnit 5 e Mockito), configuracao por variaveis de ambiente, Actuator (/actuator/health) e orquestracao via Docker Compose.

## Execucao Rapida

- Testes: ./mvnw test
- Build: ./mvnw clean package
- Containers: docker compose up --build -d
