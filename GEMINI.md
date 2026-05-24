# Social Media Microservices Architecture

This project is a multi-module Maven repository containing microservices for a social media application.

## Tech Stack
- **Language**: Java 17
- **Framework**: Spring Boot 3.x
- **Microservices Support**: Spring Cloud (2023.x)
- **Build Tool**: Maven

## Service Catalog (Located in `/services` directory)

### 1. User Service (`services/user-service`)
- **Responsibility**: Manages user registration, profiles, and authentication.
- **Port**: 8081 (Planned)

### 2. Post Service (`services/post-service`)
- **Responsibility**: Manages creation, retrieval, and deletion of posts.
- **Port**: 8082 (Planned)

### 3. Interaction Service (`services/interaction-service`)
- **Responsibility**: Manages likes, comments, and shares.
- **Port**: 8083 (Planned)

### 4. Media Service (`services/media-service`)
- **Responsibility**: Manages image and video uploads/storage.
- **Port**: 8084 (Planned)

### 5. Notification Service (`services/notification-service`)
- **Responsibility**: Manages push notifications and alerts.
- **Port**: 8085 (Planned)

## Agent Tier (Located in `/agents`)

The application uses specialized AI agents to automate development, security, and content management.

### 1. Generate Agent: Senior Technical Architect (`agents/generate.md`)
- **Role**: Creative/Technical generation (Posts, Code).
### 2. Review Agent: Senior Quality Assurance Lead (`agents/review.md`)
- **Role**: Quality assurance and content moderation.
### 3. Test Agent: Senior Test Automation Engineer (`agents/test.md`)
- **Role**: Automated QA and service health monitoring.
### 4. Security Agent: Senior Security Engineer (`agents/security.md`)
- **Role**: Threat detection and security auditing.

## Agent Instructions
- Maintain the multi-module structure.
- When adding a new service, register it in the root `pom.xml`.
- Use `lombok` for boilerplate reduction.
- Follow RESTful API standards for inter-service communication.
