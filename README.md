# Banking Microservices Architecture

![ENSET Logo](imgs/logo_enset.png)

A modern banking system built with Spring Boot microservices architecture, implementing CQRS (Command Query Responsibility Segregation) and Event Sourcing patterns with Axon Framework, and featuring an AI-powered conversational assistant via MCP (Model Context Protocol).

## Table of Contents

- [Architecture Overview](#architecture-overview)
- [Microservices](#microservices)
- [CQRS & Event Sourcing](#cqrs--event-sourcing)
- [AI Chatbot Integration](#ai-chatbot-integration)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [API Documentation](#api-documentation)

## Architecture Overview

The system follows a microservices architecture with service discovery, centralized configuration, API gateway, and domain-specific services for customer management and transfer operations.

![Architecture Schema](imgs/schema_architecture.png)

### Architecture Components

- **Service Discovery** (Eureka Server): Enables services to register and discover each other dynamically
- **Configuration Server**: Centralized configuration management for all microservices
- **API Gateway**: Single entry point for client requests with routing capabilities
- **Customer Service**: Manages customer/beneficiary data with CQRS pattern
- **Transfer Service**: Handles money transfers with business rules and event sourcing
- **Chatbot Service**: AI-powered conversational assistant exposing MCP tools

## Microservices

### 1. Discovery Service (Port 8761)

Service registry using Netflix Eureka for service registration and discovery.

![Discovery Service](imgs/discovery-senregistrer.png)

**Features:**
- Automatic service registration
- Health checks and heartbeat mechanism
- Load balancing support

### 2. Configuration Service (Port 8888)

Centralized configuration server using Spring Cloud Config.

**Features:**
- Native file-based configuration storage
- Version-controlled configuration files
- Environment-specific configurations

**Configuration Files:**
- `customer-service.properties`
- `transfer-service.properties`
- `chatbot-service.properties`

### 3. Gateway Service (Port 8080)

API Gateway using Spring Cloud Gateway.

**Features:**
- Request routing to microservices
- Load balancing
- Cross-origin resource sharing (CORS)

### 4. Customer Service (Port 8081)

Manages customer and beneficiary information using CQRS pattern.

![Customer Service](imgs/Get-customer-service.png)

**CQRS Implementation:**

![CQRS Schema](imgs/schema_cqrs.png)

**Command Side:**
- `CreateCustomerCommand`: Create a new customer/beneficiary
- `UpdateCustomerCommand`: Update customer information
- `DeleteCustomerCommand`: Delete a customer

**Query Side:**
- REST endpoints to retrieve customer data
- JPA entities for read optimization

**Business Rules:**
- RIB validation (24 alphanumeric characters)
- Person type validation (PHYSIQUE or MORALE)

**Class Diagram:**

![Class Diagram](imgs/diagramme_classes.png)

### 5. Transfer Service (Port 8082)

Handles money transfers with CQRS and Event Sourcing.

![Transfer Created](imgs/crée-trasnfert.png)

**Command Side:**
- `CreateTransferCommand`: Initiate a new transfer
- `UpdateTransferStatusCommand`: Update transfer status

**Business Rules:**
- Minimum transfer amount: 100 DH
- Balance verification (simulated for POC)
- State transitions: PENDING → EXECUTED/REJECTED/CANCELED

**Query Side:**
- Transfer view entity for read operations
- Event handlers to update read model

**H2 Console:**

![H2 Transfer](imgs/h2-transfert-crée.png)

### 6. Chatbot Service (Port 8083)

AI-powered conversational assistant using MCP (Model Context Protocol).

**Features:**
- Exposes MCP tools for querying business services
- Integrates with customer and transfer services
- Natural language interface for banking operations

**MCP Tools:**
- `CustomerTools.getBeneficiaries()`: Retrieve all beneficiaries
- `CustomerTools.getBeneficiaryById(id)`: Get beneficiary details
- `TransferTools.getAllTransfers()`: List all transfers
- `TransferTools.getTransferById(id)`: Get transfer details

## CQRS & Event Sourcing

The customer and transfer services implement CQRS with Event Sourcing using Axon Framework.

### Pattern Benefits

- **Separation of Concerns**: Read and write operations are optimized independently
- **Scalability**: Read and write models can be scaled separately
- **Audit Trail**: Complete history of all state changes through events
- **Event-Driven Architecture**: Loose coupling through event propagation

### Event Flow

1. Command is sent to the aggregate
2. Aggregate validates business rules
3. Event is generated and stored in event store
4. Event handlers update the read model
5. Query side serves optimized read operations

![Customer Created Event](imgs/customer-created.png)

## AI Chatbot Integration

The chatbot service leverages Spring AI's MCP server to expose domain-specific tools to AI assistants.

### Integration Architecture

The chatbot acts as a bridge between AI models and banking services, enabling natural language interactions with the system.

### Tool Descriptions

Each MCP tool is annotated with descriptive information to help AI models understand when and how to use them appropriately.

## Technology Stack

### Core Technologies
- **Java 21**
- **Spring Boot 4.2.0**
- **Spring Cloud 2026.0.0**

### Frameworks & Libraries
- **Axon Framework 4.13.0**: CQRS and Event Sourcing
- **Spring AI**: MCP server implementation
- **Spring Data JPA**: Data persistence
- **H2 Database**: In-memory database
- **Netflix Eureka**: Service discovery
- **Spring Cloud Gateway**: API Gateway
- **Spring Cloud Config**: Configuration management
- **WebFlux**: Reactive HTTP client

### Development Tools
- **Maven**: Build management
- **Lombok**: Code generation
- **SpringDoc OpenAPI**: API documentation

## Prerequisites

- Java 21 or higher
- Maven 3.8+
- Docker (for containerized deployment)

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd AIT-EL-MAHJOUB-ABDESSAMAD-examen-sd-enset
```

### 2. Start Services in Order

**Option A: Using Maven**

```bash
# Start Discovery Service
cd discovery-service
mvn spring-boot:run

# Start Configuration Service
cd ../config-service
mvn spring-boot:run

# Start Gateway Service
cd ../gateway-service
mvn spring-boot:run

# Start Customer Service
cd ../customer-service
mvn spring-boot:run

# Start Transfer Service
cd ../transfer-service
mvn spring-boot:run

# Start Chatbot Service
cd ../chatbot-service
mvn spring-boot:run
```

**Option B: Using Docker Compose**

```bash
docker-compose up
```

### 3. Verify Services

- **Eureka Dashboard**: http://localhost:8761
- **Config Server**: http://localhost:8888
- **API Gateway**: http://localhost:8080
- **Customer Service**: http://localhost:8081
- **Transfer Service**: http://localhost:8082
- **Chatbot Service**: http://localhost:8083

## API Documentation

### Customer Service

**Create Customer**
```http
POST /api/customers/commands
Content-Type: application/json

{
  "nom": "Doe",
  "prenom": "John",
  "rib": "ABCDEFGHIJKLMNOPQRSTUVWX",
  "typePersonne": "PHYSIQUE"
}
```

**Get All Customers**
```http
GET /api/customers/queries
```

**Get Customer by ID**
```http
GET /api/customers/queries/{id}
```

### Transfer Service

**Create Transfer**
```http
POST /api/transfers/commands
Content-Type: application/json

{
  "beneficiaryId": "beneficiary-id",
  "sourceRib": "ABCDEFGHIJKLMNOPQRSTUVWX",
  "amount": 500.00,
  "description": "Payment",
  "date": "2024-12-07",
  "type": "NORMAL"
}
```

**Get All Transfers**
```http
GET /api/transfers/queries
```

**Get Transfer by ID**
```http
GET /api/transfers/queries/{id}
```

**Update Transfer Status**
```http
PUT /api/transfers/commands/{id}/status?status=EXECUTED
```

### Chatbot Service

The chatbot service exposes MCP tools that can be consumed by AI assistants. Tools are automatically discovered and documented through the MCP protocol.

## Project Structure

```
AIT-EL-MAHJOUB-ABDESSAMAD-examen-sd-enset/
├── config-service/          # Configuration server
├── customer-service/        # Customer management (CQRS)
├── discovery-service/      # Service registry (Eureka)
├── gateway-service/        # API Gateway
├── transfer-service/       # Transfer management (CQRS)
├── chatbot-service/        # AI Chatbot (MCP)
├── imgs/                    # Documentation images
├── docker-compose.yaml      # Container orchestration
└── pom.xml                 # Parent POM
```

## Keycloak Integration (Future)

The system is prepared for OAuth2 integration with Keycloak for authentication and authorization. Configuration is commented out in the service properties files and can be enabled when needed.

![Keycloak Token](imgs/access_token_keycloak.png)

## License

This project is developed for educational purposes as part of the ENSET examination.

## Contact

For questions or support, please contact the development team.
