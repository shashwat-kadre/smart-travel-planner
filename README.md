# Smart Travel Planner — Microservices Architecture

##  Overview

Smart Travel Planner is a microservices-based application designed to help users plan trips by aggregating data from multiple internal services and external APIs. The system follows a scalable, fault-tolerant architecture using Spring Boot and Spring Cloud components.

---

##  Architecture Components

### 1. API Gateway

* Handles all incoming client requests
* Routes requests to appropriate microservices
* Acts as a single entry point

### 2. Service Discovery (Eureka)

* Maintains registry of all services
* Enables dynamic service lookup
* Eliminates hardcoded service URLs

### 3. Microservices

#### User Service

* Manages user data and preferences

#### Trip Service (Orchestrator)

* Core service responsible for trip creation
* Coordinates calls to other services

#### Weather Service

* Fetches real-time weather data from external API

#### Location Service

* Retrieves location-based data like tourist places

#### Recommendation Service

* Provides personalized travel suggestions

#### Notification Service

* Sends notifications (email/events)

---

##  Request Flow (End-to-End)

1. Client sends request:

    * Example: `POST /trips`

2. API Gateway receives request:

    * Routes request to Trip Service

3. Service Discovery:

    * Gateway queries Eureka to locate Trip Service

4. Trip Service Processing:

    * Validates request
    * Saves trip data
    * Initiates calls to other services

5. Inter-Service Communication (Synchronous)

   Trip Service calls:

    * User Service → Validate user and fetch preferences
    * Weather Service → Get weather for destination
    * Location Service → Fetch nearby attractions
    * Recommendation Service → Generate suggestions

6. External API Calls:

    * Weather Service → Calls external weather API
    * Location Service → Calls maps/places API

7. Aggregation:

    * Trip Service combines all responses into a single result

8. Response:

    * The Final response is sent back to the client via API Gateway

---

##  Inter-Microservice Communication

* Use REST-based synchronous communication
* Implemented using Feign Client
* Enables clean and declarative service calls

---

##  Fault Tolerance

* Implemented using Resilience4j
* Handles failures in external APIs or services

### Example:

* If Weather API fails:

    * Fallback response is returned
    * The System continues without crashing

---

##  Asynchronous Communication (Optional)

* Event-driven communication for non-blocking tasks

### Example:

1. Trip is created
2. Event is published
3. Notification Service consumes event
4. Sends email to user

---

##  Dependency Flow

Trip Service depends on below:

* User Service
* Weather Service
* Location Service
* Recommendation Service

Other services remain independent and loosely coupled.

---

##  Database Design

* Each service has its own database
* Ensures data isolation and scalability

| Service          | Database |
|------------------|----------|
| User Service     | user_db  |
| Trip Service     | trip_db  |
| Weather Service  | No DB    |
| Location Service | Optional |
| Recommendation   | Optional |

---

##  Technologies Used

* Spring Boot → Microservice development
* Sprint Security → Securing the services
* Spring Cloud Gateway → API Gateway
* Eureka Server → Service Discovery
* OpenFeign → Inter-service communication
* Resilience4j → Fault tolerance
* MySQL/PostgreSQL → Databases
* External APIs → Weather & Location data

---

##  Key Design Principles

* Microservices architecture
* Loose coupling between services
* Single Responsibility Principle
* API Gateway pattern
* Service Discovery pattern
* Fault-tolerant design

---

##  Summary

The system uses a centralized orchestration approach where the Trip Service aggregates data from multiple microservices and external APIs. It ensures scalability, fault tolerance, and maintainability using modern microservices patterns and Spring Cloud technologies.
