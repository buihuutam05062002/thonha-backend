# Thợ Nhà — Backend

REST API and STOMP WebSocket service for a platform that connects customers with at-home repair professionals.

The backend supports request creation and matching, quotations, chat, wallet payments, location tracking, reviews, warranties, worker wallets, and system administration.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)

<svg xmlns="http://www.w3.org/2000/svg" width="119" height="20" role="img" aria-label="Spring Boot: 4.1">
  <title>Spring Boot: 4.1</title>
</svg>

![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-ready-DC382D?logo=redis&logoColor=white)

## Features

**Customers**
- Register, sign in, refresh tokens, and manage profiles
- Manage addresses and upload profile images
- Create repair requests with descriptions, categories, addresses, and images
- Receive quotations, select a worker, and track status and job location
- Chat, submit reviews and complaints, and request warranty service
- Top up wallets and make payments

**Workers**
- Register profiles, documents, specialties, work schedules, and service areas
- Receive requests, update job status, and share location
- Manage income, wallets, transactions, and warranty schedules
- View dashboards and job statistics

**Administrators**
- Approve or reject worker applications
- Manage users, categories, wallets, and balance adjustments
- Manage commission policies and statistics
- Process complaints

**Platform**
- JWT access and refresh tokens
- Role-based access control: `ADMIN`, `WORKER`, `CUSTOMER`
- JWT-authenticated STOMP WebSocket
- MySQL, Redis, and Flyway-style SQL migrations
- Gemini for incident classification, Goong Maps, Cloudinary, and SePay
- Validation, standardized API responses, and global exception handling

## Tech stack

| Area | Technology |
|---|---|
| Language / framework | Java 17, Spring Boot 3.4.3, Spring MVC, Spring WebFlux |
| Security | Spring Security, JJWT |
| Database | MySQL 8, Spring Data JPA/Hibernate |
| Cache | Spring Data Redis |
| Realtime | Spring WebSocket + STOMP |
| AI / Maps / Storage | Google Gemini, Goong Maps, Cloudinary |
| Payment | SePay webhook |
| Mapping / validation | MapStruct, Lombok, Bean Validation |
| API docs | SpringDoc OpenAPI |
| Build / testing | Gradle, JUnit 5, Spring Boot Test |

## Architecture

```mermaid
flowchart LR
    FE[React SPA] -->|REST /api/v1| API[Spring Boot API]
    FE <-->|STOMP /ws| API
    API --> DB[(MySQL)]
    API -->|cache| R[(Redis)]
    API -->|incident classification| G[Google Gemini]
    API -->|maps| GO[Goong Maps]
    API -->|images| CL[(Cloudinary)]
    BANK[Bank transfer] --> SP[SePay] -->|webhook| API
```

### Worker wallets and SePay

```mermaid
sequenceDiagram
    participant W as Worker
    participant A as API
    participant S as SePay
    participant B as Banking app
    W->>A: Create wallet top-up request
    A-->>W: Top-up code
    W->>B: Transfer money with the top-up code
    B->>S: Record the transaction
    S->>A: POST webhook with API key
    A->>A: Validate the code, verify the amount, and credit the wallet
```

## Project structure

```text
src/main/java/com/thonha/backend/
├── controller/   REST and WebSocket controllers
├── service/      Business logic
├── repository/   Spring Data JPA repositories
├── entity/       JPA entities
├── dto/          Request/response objects
├── enums/        Domain states and types
├── security/     JWT filter, JWT service, and STOMP authentication
├── config/       Security, CORS, Redis, WebSocket, and data initialization
└── common/       API responses, error codes, and exception handling
src/main/resources/
├── application.yaml
└── db/migration/
```

## Getting started

### Prerequisites

- JDK 17
- MySQL 8
- Redis
- Optional: Cloudinary, Goong Maps, Gemini, and SePay

### Configure environment variables

| Variable | Description |
|---|---|
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | MySQL connection |
| `SERVER_PORT` | HTTP port; defaults to `8080` |
| `REDIS_HOST`, `REDIS_PORT`, `REDIS_USERNAME`, `REDIS_PASSWORD`, `REDIS_SSL` | Redis connection |
| `JWT_SECRET`, `JWT_ACCESS_MINUTES`, `JWT_REFRESH_DAYS` | Token secret and expiration settings |
| `CORS_ALLOWED_ORIGINS` | Frontend origin, for example `http://localhost:5173` |
| `CLOUDINARY_URL` | Cloudinary configuration |
| `GOONG_API_KEY` | Goong Maps API |
| `GEMINI_API_KEY`, `GEMINI_MODEL`, `GEMINI_FALLBACK_MODELS` | Gemini incident classification |
| `SEPAY_BANK_ACCOUNT`, `SEPAY_BANK_NAME`, `SEPAY_ACCOUNT_HOLDER`, `SEPAY_API_KEY`, `SEPAY_TOPUP_PREFIX` | SePay wallet top-ups |
| `ADMIN_EMAIL`, `ADMIN_PASSWORD`, `ADMIN_PHONE` | Initial administrator account |

Example configuration:

```dotenv
DB_URL=jdbc:mysql://localhost:3306/thonha?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
DB_USERNAME=root
DB_PASSWORD=your_password

REDIS_HOST=localhost
REDIS_PORT=6379
REDIS_SSL=false

JWT_SECRET=replace_with_a_long_random_secret
JWT_ACCESS_MINUTES=30
JWT_REFRESH_DAYS=7

CORS_ALLOWED_ORIGINS=http://localhost:5173
SERVER_PORT=8080
```

The API runs at `http://localhost:8080/api/v1`. The WebSocket endpoint is `/ws`.

### Tests

```bash
./gradlew test
```

The current test suite includes unit tests for commission calculations, daily income totals, and review distributions.

## API overview

Base prefix: `/api/v1`

| Prefix | Purpose |
|---|---|
| `/auth` | Register, sign in, refresh, and sign out |
| `/users` | User profiles and avatars |
| `/addresses` | Address management |
| `/service-categories` | Service categories |
| `/repair-requests` | Create, search for, and track repair requests |
| `/quotations` | Quotations |
| `/chats` | Request-specific chat |
| `/complaints`, `/reviews` | Complaints and reviews |
| `/warranty-claims` | Customer-side warranty requests |
| `/worker/*` | Worker dashboard, schedules, profiles, wallets, and income |
| `/worker/warranties` | Worker-side warranty processing |
| `/maps`, `/ai` | Maps and AI classification |
| `/admin/*` | User, worker, wallet, commission, complaint, and statistics management |
| `/payments/sepay/webhook` | SePay webhook |

## WebSocket

STOMP endpoint: `/ws`

- Simple broker: `/topic`, `/queue`
- Application destination prefix: `/app`
- Send the JWT in the `Authorization: Bearer <access-token>` header when connecting
- The frontend can subscribe to `/topic/user/{userId}/{topic}`

## Health and API documentation

- Health: `GET /actuator/health`
- Swagger UI: `/swagger-ui/index.html`
