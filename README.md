# Thợ Nhà — Backend 

REST API và STOMP WebSocket service cho nền tảng kết nối khách hàng với thợ sửa chữa tại nhà.

Backend hỗ trợ tạo và ghép yêu cầu, báo giá, chat, thanh toán ví, theo dõi vị trí, đánh giá, bảo hành, ví thợ và quản trị hệ thống.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)

<svg xmlns="http://www.w3.org/2000/svg" width="119" height="20" role="img" aria-label="Spring Boot: 4.1"><title>Spring Boot: 4.1</title><filter id="blur"><feGaussianBlur stdDeviation="16"/></filter><linearGradient id="s" x2="0" y2="100%"><stop offset="0" stop-color="#bbb" stop-opacity=".1"/><stop offset="1" stop-opacity=".1"/></linearGradient><clipPath id="r"><rect width="119" height="20" rx="3"/></clipPath><g clip-path="url(#r)"><rect width="92" height="20" fill="#555"/><rect x="92" width="27" height="20" fill="#67ac09"/><rect width="119" height="20" fill="url(#s)"/></g><g fill="#fff" text-anchor="middle" font-family="Verdana,Geneva,DejaVu Sans,sans-serif" text-rendering="geometricPrecision" font-size="110"><image x="5" y="3" width="14" height="14" href="data:image/svg+xml;base64,PHN2ZyBmaWxsPSIjNkRCMzNGIiByb2xlPSJpbWciIHZpZXdCb3g9IjAgMCAyNCAyNCIgeG1sbnM9Imh0dHA6Ly93d3cudzMub3JnLzIwMDAvc3ZnIj48dGl0bGU+U3ByaW5nIEJvb3Q8L3RpdGxlPjxwYXRoIGQ9Im0yMy42OTMgMTAuNzA1OC00LjczLTguMTg0NGMtLjQwOTQtLjcxMDYtMS40MTY2LTEuMjk0Mi0yLjI0MDItMS4yOTQySDcuMjcyNWMtLjgxOSAwLTEuODMwOC41ODM2LTIuMjQwMiAxLjI5NDJMLjMwNyAxMC43MDU4Yy0uNDA5NS43MTA2LS40MDk1IDEuODczIDAgMi41ODM3bDQuNzI1MiA4LjE4OWMuNDA5NC43MTA3IDEuNDE2NiAxLjI5NDMgMi4yNDAyIDEuMjk0M2g5LjQ1NWMuODE5IDAgMS44MjYtLjU4MzYgMi4yNDAyLTEuMjk0Mmw0LjcyNTItOC4xODljLjQwOTUtLjcxMDcuNDA5NS0xLjg3MzIgMC0yLjU4Mzh6TTEwLjk3NjMgNS43NTQ3YzAtLjUzNjUuNDM3Ny0uOTc0Mi45NzQyLS45NzQycy45NzQyLjQzNzcuOTc0Mi45NzQydjUuODIxN2MwIC41MzY2LS40Mzc3Ljk3NDItLjk3NDIuOTc0MnMtLjk3NDItLjQzNzYtLjk3NDItLjk3NDJ6bS45NzQyIDEyLjQyOTRjLTMuNjQyNyAwLTYuNjA3Ny0yLjk2NS02LjYwNzctNi42MDc3LjAwNDctMi4wODk2Ljk5My00LjA1MjEgMi42Njg1LTUuMzA0YS44NjU3Ljg2NTcgMCAwIDEgMS4yMTQyLjE3ODguODY1Ny44NjU3IDAgMCAxLS4xNzg4IDEuMjE0M2MtMi4xNjAyIDEuNjA0OC0yLjYxMiA0LjY1OTItMS4wMDcyIDYuODE5NCAxLjYwNDkgMi4xNjAzIDQuNjU5MyAyLjYxMiA2LjgxOTUgMS4wMDcyIDEuMjM3OC0uOTE3NyAxLjk2NzMtMi4zNzIgMS45NjczLTMuOTE1N2E0Ljg5NzIgNC44OTcyIDAgMCAwLTEuOTg2MS0zLjkyNWMtLjM4Ni0uMjgyNC0uNDY2LS44Mjg0LS4xODM2LTEuMjE0My4yODI0LS4zODYuODI4My0uNDY2IDEuMjE0My0uMTgzNSAxLjY4OTUgMS4yNDcxIDIuNjgyNiAzLjIyMzggMi42ODczIDUuMzIyOCAwIDMuNjQ3NC0yLjk2NSA2LjYwNzctNi42MDc3IDYuNjA3N3oiLz48L3N2Zz4="/><g transform="scale(.1)"><g aria-hidden="true" fill="#010101"><text x="555" y="150" fill-opacity=".8" filter="url(#blur)" textLength="650">Spring Boot</text><text x="555" y="150" fill-opacity=".3" textLength="650">Spring Boot</text></g><text x="555" y="140" textLength="650">Spring Boot</text></g><g transform="scale(.1)"><g aria-hidden="true" fill="#010101"><text x="1045" y="150" fill-opacity=".8" filter="url(#blur)" textLength="170">4.1</text><text x="1045" y="150" fill-opacity=".3" textLength="170">4.1</text></g><text x="1045" y="140" textLength="170">3.4</text></g></g></svg>






![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql&logoColor=white)
![Redis](https://img.shields.io/badge/Redis-ready-DC382D?logo=redis&logoColor=white)


## Features

**Customers**
- Đăng ký, đăng nhập, làm mới token và quản lý hồ sơ
- Quản lý địa chỉ và tải ảnh đại diện
- Tạo yêu cầu sửa chữa kèm mô tả, danh mục, địa chỉ và hình ảnh
- Nhận báo giá, chọn thợ, theo dõi trạng thái và vị trí công việc
- Chat, đánh giá, gửi khiếu nại và yêu cầu bảo hành
- Nạp ví và thanh toán

**Workers**
- Đăng ký hồ sơ, tài liệu, chuyên môn, lịch làm việc và khu vực hoạt động
- Nhận yêu cầu, cập nhật trạng thái công việc và vị trí
- Quản lý thu nhập, ví, giao dịch và lịch bảo hành
- Xem dashboard và thống kê công việc

**Admin**
- Duyệt hoặc từ chối hồ sơ thợ
- Quản lý người dùng, danh mục, ví và điều chỉnh số dư
- Quản lý chính sách hoa hồng và thống kê
- Xử lý khiếu nại

**Platform**
- JWT access + refresh tokens
- Role-based access: `ADMIN`, `WORKER`, `CUSTOMER`
- STOMP WebSocket có xác thực JWT
- MySQL, Redis và Flyway-style SQL migrations
- Gemini phân loại sự cố, Goong Maps, Cloudinary và SePay
- Validation, API response thống nhất và global exception handling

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

### Ví thợ và SePay

```mermaid
sequenceDiagram
    participant W as Thợ
    participant A as API
    participant S as SePay
    participant B as Banking app
    W->>A: Tạo yêu cầu nạp ví
    A-->>W: Mã nạp tiền
    W->>B: Chuyển khoản kèm mã nạp
    B->>S: Ghi nhận giao dịch
    S->>A: POST webhook kèm API key
    A->>A: Kiểm tra mã, đối chiếu số tiền và cộng vào ví
```

## Project structure

```text
src/main/java/com/thonha/backend/
├── controller/   REST và WebSocket controllers
├── service/      Business logic
├── repository/   Spring Data JPA repositories
├── entity/       JPA entities
├── dto/          Request/response objects
├── enums/        Domain states và types
├── security/     JWT filter, JWT service và STOMP authentication
├── config/       Security, CORS, Redis, WebSocket và khởi tạo dữ liệu
└── common/       API response, error codes và exception handling
src/main/resources/
├── application.yaml
└── db/migration/
```

## Getting started

### Prerequisites

- JDK 17
- MySQL 8
- Redis
- Tùy chọn: Cloudinary, Goong Maps, Gemini và SePay

### Configure environment variables

| Variable | Description |
|---|---|
| `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` | Kết nối MySQL |
| `SERVER_PORT` | HTTP port, mặc định `8080` |
| `REDIS_HOST`, `REDIS_PORT`, `REDIS_USERNAME`, `REDIS_PASSWORD`, `REDIS_SSL` | Kết nối Redis |
| `JWT_SECRET`, `JWT_ACCESS_MINUTES`, `JWT_REFRESH_DAYS` | Khóa và thời hạn token |
| `CORS_ALLOWED_ORIGINS` | Frontend origin, ví dụ `http://localhost:5173` |
| `CLOUDINARY_URL` | Cấu hình Cloudinary |
| `GOONG_API_KEY` | Goong Maps API |
| `GEMINI_API_KEY`, `GEMINI_MODEL`, `GEMINI_FALLBACK_MODELS` | Gemini phân loại sự cố |
| `SEPAY_BANK_ACCOUNT`, `SEPAY_BANK_NAME`, `SEPAY_ACCOUNT_HOLDER`, `SEPAY_API_KEY`, `SEPAY_TOPUP_PREFIX` | SePay nạp ví |
| `ADMIN_EMAIL`, `ADMIN_PASSWORD`, `ADMIN_PHONE` | Tài khoản admin khởi tạo |

Ví dụ cấu hình:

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



API chạy tại `http://localhost:8080/api/v1`. WebSocket endpoint là `/ws`.

### Tests

```bash
./gradlew test
```

Test suite hiện có unit test cho tính toán hoa hồng, tổng thu nhập theo ngày và phân phối đánh giá.

## API overview

Base prefix: `/api/v1`

| Prefix | Purpose |
|---|---|
| `/auth` | Register, login, refresh và logout |
| `/users` | Hồ sơ người dùng và avatar |
| `/addresses` | Quản lý địa chỉ |
| `/service-categories` | Danh mục dịch vụ |
| `/repair-requests` | Tạo, tìm kiếm và theo dõi yêu cầu sửa chữa |
| `/quotations` | Báo giá |
| `/chats` | Chat theo yêu cầu |
| `/complaints`, `/reviews` | Khiếu nại và đánh giá |
| `/warranty-claims` | Bảo hành phía khách hàng |
| `/worker/*` | Dashboard, lịch, hồ sơ, ví và thu nhập thợ |
| `/worker/warranties` | Xử lý bảo hành phía thợ |
| `/maps`, `/ai` | Bản đồ và phân loại AI |
| `/admin/*` | Quản lý người dùng, thợ, ví, hoa hồng, khiếu nại và thống kê |
| `/payments/sepay/webhook` | SePay webhook |

## WebSocket

Endpoint STOMP: `/ws`

- Simple broker: `/topic`, `/queue`
- Application destination prefix: `/app`
- Gửi JWT trong header `Authorization: Bearer <access-token>` khi kết nối
- Frontend có thể subscription tại `/topic/user/{userId}/{topic}`

## Health and API docs

- Health: `GET /actuator/health`
- Swagger UI: `/swagger-ui/index.html`
