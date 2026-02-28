# Expense Tracker API

A RESTful Expense Tracker application built with **Spring Boot 3**, **MyBatis**, **MySQL**, and **JWT Authentication**.

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.3**
- **Spring Security** with JWT (jjwt 0.12.5)
- **MyBatis** (ORM / SQL mapper)
- **H2** (file-based database — no install needed)
- **Lombok** (boilerplate reduction)
- **Maven** (build tool — includes Maven Wrapper for standalone builds)

## Project Structure

```
src/main/java/com/expense/tracker/
├── ExpenseTrackerApplication.java      # Main entry point
├── config/
│   └── SecurityConfig.java             # Spring Security + JWT config
├── controller/
│   ├── AuthController.java             # Register & Login endpoints
│   ├── CategoryController.java         # Category CRUD endpoints
│   └── ExpenseController.java          # Expense CRUD + filter/summary
├── dao/
│   ├── UserMapper.java                 # MyBatis mapper interface for users
│   ├── CategoryMapper.java             # MyBatis mapper interface for categories
│   └── ExpenseMapper.java              # MyBatis mapper interface for expenses
├── dto/
│   ├── RegisterRequest.java            # Registration payload
│   ├── LoginRequest.java               # Login payload
│   ├── AuthResponse.java               # JWT token response
│   ├── CategoryRequest.java            # Category create/update payload
│   ├── CategoryResponse.java           # Category response
│   ├── ExpenseRequest.java             # Expense create/update payload
│   ├── ExpenseResponse.java            # Expense response
│   ├── ExpenseSummary.java             # Expense summary with category breakdown
│   └── ApiErrorResponse.java           # Standardized error response
├── exception/
│   ├── ResourceNotFoundException.java  # 404 errors
│   ├── DuplicateResourceException.java # 409 errors
│   ├── UnauthorizedException.java      # 401 errors
│   └── GlobalExceptionHandler.java     # Centralized exception handling
├── model/
│   ├── User.java                       # User entity
│   ├── Category.java                   # Category entity
│   └── Expense.java                    # Expense entity
├── security/
│   ├── CustomUserDetailsService.java   # Spring Security UserDetailsService
│   ├── JwtTokenProvider.java           # JWT token generation & validation
│   └── JwtAuthenticationFilter.java    # JWT filter for requests
├── service/
│   ├── AuthService.java                # Auth service interface
│   ├── CategoryService.java            # Category service interface
│   ├── ExpenseService.java             # Expense service interface
│   └── impl/
│       ├── AuthServiceImpl.java        # Auth service implementation
│       ├── CategoryServiceImpl.java    # Category service implementation
│       └── ExpenseServiceImpl.java     # Expense service implementation
└── util/
    └── SecurityUtil.java               # Get current authenticated user
```

## Prerequisites

- **Java 17+**
- **MySQL 8.0+**
- **Maven 3.8+** *(optional — Maven Wrapper is included)*

## Database Setup

1. Create the database and tables by running:
```sql
source src/main/resources/schema.sql
```

2. Update database credentials in `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/expense_tracker
    username: your_username
    password: your_password
```

## Build & Run

This project uses the **Maven Wrapper** (`mvnw`) and a local settings file, so it builds independently. All dependencies are fetched directly from Maven Central.

```bash
# Build the project (Windows)
mvnw.cmd clean install

# Build the project (Linux/macOS)
./mvnw clean install

# Run the application (Windows)
mvnw.cmd spring-boot:run

# Run the application (Linux/macOS)
./mvnw spring-boot:run
```

The application starts on **http://localhost:8080**.

## API Endpoints

### Authentication
| Method | Endpoint             | Description         | Auth Required |
|--------|----------------------|---------------------|---------------|
| POST   | `/api/auth/register` | Register a new user | No            |
| POST   | `/api/auth/login`    | Login & get JWT     | No            |

### Categories
| Method | Endpoint               | Description           | Auth Required |
|--------|------------------------|-----------------------|---------------|
| POST   | `/api/categories`      | Create a category     | Yes           |
| GET    | `/api/categories`      | List all categories   | Yes           |
| GET    | `/api/categories/{id}` | Get category by ID    | Yes           |
| PUT    | `/api/categories/{id}` | Update a category     | Yes           |
| DELETE | `/api/categories/{id}` | Delete a category     | Yes           |

### Expenses
| Method | Endpoint               | Description                    | Auth Required |
|--------|------------------------|--------------------------------|---------------|
| POST   | `/api/expenses`        | Create an expense              | Yes           |
| GET    | `/api/expenses`        | List expenses (with filters)   | Yes           |
| GET    | `/api/expenses/{id}`   | Get expense by ID              | Yes           |
| PUT    | `/api/expenses/{id}`   | Update an expense              | Yes           |
| DELETE | `/api/expenses/{id}`   | Delete an expense              | Yes           |
| GET    | `/api/expenses/summary`| Get expense summary            | Yes           |

### Query Parameters for `GET /api/expenses`
- `categoryId` — Filter by category
- `startDate` — Filter from date (ISO format: `2026-01-01`)
- `endDate` — Filter to date (ISO format: `2026-12-31`)

### Query Parameters for `GET /api/expenses/summary`
- `startDate` — Summary from date
- `endDate` — Summary to date

## Usage Examples

### Register
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john",
    "email": "john@example.com",
    "password": "secret123",
    "firstName": "John",
    "lastName": "Doe"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "john", "password": "secret123"}'
```

### Create Category (use token from login response)
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Authorization: Bearer <YOUR_TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"name": "Food", "description": "Food & dining expenses"}'
```

### Create Expense
```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Authorization: Bearer <YOUR_TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{
    "amount": 25.50,
    "description": "Lunch at restaurant",
    "expenseDate": "2026-02-27",
    "categoryId": 1
  }'
```

### Get Expenses with Filters
```bash
curl "http://localhost:8080/api/expenses?startDate=2026-02-01&endDate=2026-02-28&categoryId=1" \
  -H "Authorization: Bearer <YOUR_TOKEN>"
```

### Get Expense Summary
```bash
curl "http://localhost:8080/api/expenses/summary?startDate=2026-01-01&endDate=2026-12-31" \
  -H "Authorization: Bearer <YOUR_TOKEN>"
```

## Running Tests

```bash
# Windows
mvnw.cmd test

# Linux/macOS
./mvnw test
```

## License

This project is for educational purposes.

