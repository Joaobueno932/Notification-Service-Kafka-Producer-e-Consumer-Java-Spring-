## Notification Service – Kafka Producer e Consumer (Java + Spring)

## Visão Geral

Serviço de notificações com envio assíncrono via Kafka e armazenamento de status.

## Funcionalidades

* Producer de eventos de notificação
* Consumer com retentativas e DLT
* Tipos: email, SMS e push simulados
* Painel de status via endpoint

## Tecnologias Utilizadas

* Java 21
* Spring Boot 3
* Spring Kafka
* Confluent Schema Registry opcional
* Testcontainers

## Pré-requisitos

* JDK 21
* Docker
* Maven

## Como Executar

```bash
git clone https://github.com/seu-usuario/notification-kafka-java.git
cd notification-kafka-java
docker compose up -d
mvn spring-boot:run
```

## Scripts Disponíveis

* `mvn spring-boot:run`
* `mvn test`
* `mvn package`

## Estrutura do Projeto

```
src/main/java/.../producer/
src/main/java/.../consumer/
src/main/java/.../controller/
src/test/java/.../integration/   # Testcontainers
```

## Habilidades Demonstradas

* Mensageria com Kafka
* Padrões de retentativa e DLT
* Testes de integração reais

---
