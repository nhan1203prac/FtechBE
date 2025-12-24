# FTech Backend

Enterprise-grade Spring Boot application with modular architecture, RBAC, and modern Java 21 features.

## 🏗️ Tech Stack

- **Java 21** (LTS) with Virtual Threads support
- **Spring Boot 2.7.18**
- **PostgreSQL 17** (Alpine)
- **MapStruct 1.5.5** for DTO mapping
- **JWT** Authentication (HS512)
- **Lombok** for boilerplate reduction
- **Docker** + Docker Compose

## 📦 Module Architecture

```
FTECHBE/
├── module-common/          # Shared utilities, exceptions, base entities
├── module-auth-bom/        # Authentication logic (User, Role, JWT)
├── module-auth-res/        # Auth REST endpoints (Login)
├── module-qtht-bom/        # Admin logic (Person, Menu, RBAC)
├── module-qtht-res/        # Admin REST endpoints (User/Menu management)
├── module-dmdc-bom/        # Category business logic
├── module-dmdc-res/        # Category REST endpoints
└── module-server/          # Main application runner
```

## 🚀 Quick Start

### Prerequisites
- Java 21
- Docker & Docker Compose
- Maven 3.9+

### 1. Start Database
```bash
docker-compose up -d postgres
```

### 2. Run Application
```bash
mvn clean compile
mvn spring-boot:run -pl module-server
```

### 3. Access API
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **Health Check**: http://localhost:8080/api/management/health
- **API Docs**: http://localhost:8080/api/api-docs

## 🔒 Security Features

### JWT Authentication
- **Algorithm**: HS512
- **Expiration**: 24 hours
- **Refresh Token**: 7 days
- **Header**: `Authorization: Bearer <token>`

### RBAC (Role-Based Access Control)
- **Entities**: `User`, `Role`, `Person`, `Menu`, `UserRole`, `RoleMenu`
- **Admin Flag**: `Person.isAdmin` grants full menu access
- **Dynamic Roles**: Roles stored in database, no hardcoded `ROLE_` prefix

### Error Handling
- **401 Unauthorized**: `JwtAuthenticationEntryPoint`
- **403 Forbidden**: `JwtAccessDeniedHandler`
- Custom `GlobalExceptionHandler` for all exceptions

## 🗄️ Database Schema

### Core Tables
- `users` - User accounts (login credentials)
- `person` - User profiles (name, email, isAdmin)
- `roles` - Role definitions
- `menus` - Navigation menu items
- `user_role` - User-to-Role mapping
- `role_menu` - Role-to-Menu permissions
- `categories` - Category master data

## 🛠️ Development

### Building
```bash
# Clean build
mvn clean install

# Skip tests
mvn clean install -DskipTests

# Build Docker image
docker-compose build
```

### Running Tests
```bash
mvn test
```

### Code Generation
MapStruct generates implementation classes during compilation:
```bash
mvn clean compile
# Check: target/generated-sources/annotations/
```

## 🌍 Internationalization (i18n)

Located in `module-server/src/main/resources/i18n/`:
- `messages.properties` (English)
- `messages_vi.properties` (Vietnamese)

Usage:
```java
Translator.toLocale("role.description.user");
```

## 📝 API Endpoints

### Authentication (`/api/v1/auth`)
- `POST /login` - Login with username/password

### Admin - Users (`/api/v1/users`)
- `POST /register` - Create new user + person + assign role

### Admin - Menus (`/api/v1/menus`)
- `GET /` - Get menus based on user roles (🔒 Auth required)

### Categories (`/api/v1/categories`)
- `GET /` - List all categories
- `POST /` - Create category

## 🐳 Docker

### Full Stack
```bash
docker-compose up -d
```

### PostgreSQL Only
```bash
docker-compose up -d postgres
```

### Environment Variables
See `docker-compose.yml` for configuration.

## 📋 Coding Standards

- **DTOs**: Use MapStruct for Entity ↔ DTO mapping
- **Entities**: All extend `BaseEntity` (UUID, auditing)
- **Repositories**: JPA repositories with custom queries
- **Services**: Interface + Impl pattern
- **Controllers**: RESTful, return `ApiResponse<T>`
- **Exceptions**: Use `AppException` with i18n keys

## 📚 Documentation

- Implementation details: See `walkthrough.md` artifact
- Task tracking: See `task.md` artifact

## 🤝 Contributing

1. Follow existing module structure
2. Use MapStruct for DTOs
3. Add i18n keys for user-facing messages
4. Write tests for new features

## 📄 License

Proprietary - FTech Enterprise System
