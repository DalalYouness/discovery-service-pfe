# Discovery Service PFE

This service is part of my final year master's degree project.

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java" alt="Java 21" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.6-brightgreen?style=for-the-badge&logo=springboot" alt="Spring Boot 4.0.6" />
  <img src="https://img.shields.io/badge/Eureka-Netflix-blue?style=for-the-badge&logo=netflix" alt="Netflix Eureka" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven" alt="Maven Build" />
</p>

A modern microservice discovery server built with Java and Spring Boot, designed to register and manage service instances in a distributed architecture.

This project acts as the central registry in a microservices ecosystem, allowing services to discover one another dynamically and communicate through a scalable, resilient infrastructure.

## Overview

In distributed systems, services often need to find and communicate with each other without hardcoded addresses. This project solves that problem by using Netflix Eureka, a service registry and discovery tool that enables dynamic service lookup.

The application runs as a Eureka Server and keeps track of all microservices that register with it. It provides a dashboard for monitoring service health and status, which is essential for production-grade distributed systems.

## Why this project matters

- Enables service discovery in a microservices architecture
- Reduces manual configuration and service coupling
- Improves scalability and maintainability
- Supports dynamic service registration and deregistration
- Provides a centralized service registry for monitoring and orchestration

## Key features

- Eureka Server setup for service registration
- Spring Boot-based application architecture
- Java 21 development environment
- Lightweight and production-oriented configuration
- Ready to be extended with additional microservices

## Tech Stack

- Java 21
- Spring Boot 4.0.6
- Spring Cloud
- Netflix Eureka Server
- Maven

## Project structure

```text
discovery-service-pfe/
├── .mvn/
│   └── wrapper/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/dalal/discoveryservicepfe/
│   │   │       └── DiscoveryServicePfeApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Application configuration

The service is configured on port 8761 and disables client registration to act as a standalone discovery server.

```properties
spring.application.name=discovery-service-pfe
server.port=8761
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
```

## Getting started

### Prerequisites

- Java 21+
- Maven or Maven Wrapper
- Internet access for Maven dependencies

### Run the application

```bash
./mvnw spring-boot:run
```

or on Windows:

```bash
mvnw.cmd spring-boot:run
```

### Access the Eureka dashboard

Once the application is running, open the following URL in your browser:

```text
http://localhost:8761
```

This dashboard shows the current status of registered services and allows developers to monitor the discovery layer in real time.

## Architecture role

This repository is a discovery service, which is a critical component in a microservices ecosystem. It acts as the registry where microservices register themselves and discover each other automatically.

Typical flow:

1. A microservice starts
2. It registers itself with the Eureka server
3. Other services query the registry to locate it
4. Requests are routed without hardcoded hostnames or ports

## What I built

This project demonstrates foundational backend and distributed systems skills, including:

- Java application development
- Spring Boot configuration
- Microservice architecture fundamentals
- Service registration and discovery using Eureka
- Modern backend tooling with Maven

## Professional impact

This project reflects a strong understanding of backend engineering and system design. It is especially relevant for roles involving:

- Java backend development
- Spring Boot microservices
- Distributed systems
- Cloud-native application architecture
- Enterprise application integration

---

Built with passion for scalable backend systems and cloud-ready architecture.
