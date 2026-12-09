
# MealRush - Food Delivery Application

## Project Overview

MealRush is a Java-based food delivery web application developed
as a hands-on DevOps portfolio project.

The project demonstrates application development, containerization,
cloud deployment, database integration, secure configuration,
version control, and deployment troubleshooting.

## Technology Stack

| Category | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java 17, Spring Boot |
| Database | MySQL 8.0 |
| Build Tool | Maven |
| Containerization | Docker |
| Cloud Platform | AWS EC2 |
| Operating System | Ubuntu Linux |
| Version Control | Git and GitHub |

## Application Architecture

```mermaid
flowchart TD
    A[User Browser] -->|HTTP Port 8080| B[AWS EC2 - Ubuntu]
    B --> C[Docker Application Container]
    C --> D[Spring Boot Application]
    D --> E[HikariCP Connection Pool]
    E -->|Docker Private Network| F[MySQL Container]
    F --> G[Persistent Docker Volume]
```

## Implemented Features

- Responsive food delivery website
- Food menu with 12 dishes
- Java Spring Boot backend
- MySQL database connectivity
- Docker-based application deployment
- Custom Docker networking
- Persistent database storage
- Environment-based database credentials
- Automatic container restart policies
- AWS EC2 cloud deployment
- Application availability verification
- Versioned Docker images and rollback strategy

## Build Instructions

Clone the repository:

```bash
git clone https://github.com/vishnu9188/mealrush-food-delivery.git
cd mealrush-food-delivery
```

Build the application:

```bash
./mvnw clean package -DskipTests
```

Build the Docker image:

```bash
docker build -t mealrush:3.5 .
```

## Deployment Architecture

The application is deployed on an AWS EC2 Ubuntu instance
using two Docker containers:

- mealrush-app: Spring Boot application
- mealrush-db: MySQL database

Both containers communicate through a custom Docker network
named mealrush-network.

MySQL data is stored in a persistent Docker volume named
mealrush-mysql-data.

Database credentials must be configured separately before
starting the application containers.

## Application Verification

Check running containers:

```bash
docker ps
```

Check application availability:

```bash
curl -I http://localhost:8080/
```

Check application logs:

```bash
docker logs mealrush-app
```

## Security Practices

- Externalized database credentials
- Restricted environment file permissions
- Private container-to-container database communication
- No published MySQL host port
- Fine-grained GitHub token permissions
- Explicit Git staging to avoid unwanted files

## Troubleshooting Experience

- Docker container restart issues
- MySQL authentication and connectivity issues
- EC2 memory limitations
- Linux swap configuration
- Application startup verification
- Git authentication and author configuration

## Project Roadmap

- [x] Spring Boot application
- [x] Docker containerization
- [x] MySQL integration
- [x] AWS EC2 deployment
- [x] Responsive frontend
- [x] GitHub source code management
- [ ] Dynamic food menu REST API
- [ ] Shopping cart functionality
- [ ] Checkout and order persistence
- [ ] AWS IAM integration
- [ ] Docker Hub integration
- [ ] Jenkins CI/CD pipeline
- [ ] SonarQube code quality analysis
- [ ] Kubernetes deployment
- [ ] Terraform infrastructure automation
- [ ] Ansible configuration management
- [ ] Prometheus and Grafana monitoring
- [ ] Custom domain and HTTPS

## Current Version

MealRush v3.5

The project is under active development as an end-to-end
DevOps learning and portfolio project.

## Author

**Vishnu M**

Aspiring DevOps and Cloud Engineer

GitHub: https://github.com/vishnu9188

