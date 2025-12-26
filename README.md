# Santa's Workshop API

A REST API built with Spring Boot using Hexagonal Architecture.

## 🏗️ Architecture

This project implements Hexagonal Architecture with clear separation of concerns:

```
com.workshop/
├── domain/                  # Core business logic (framework-independent)
│   ├── model/              # Entities: Gift, Elf, Delivery + Enums
│   ├── port/
│   │   ├── in/            # Input Ports (Use Cases interfaces)
│   │   └── out/           # Output Ports (Repository interfaces)
│   └── service/           # Domain services (not used in this project)
│
├── application/            # Application layer
│   └── service/           # Use case implementations (GiftService, ElfService, DeliveryService)
│
└── adapter/               # Adapters to external world
    ├── in/
    │   └── web/          # REST Controllers, DTOs, Mappers
    └── out/
        └── persistence/  # In-memory repository implementations
```

### Why Hexagonal Architecture?

1. **Business logic independence**: Domain layer has no Spring dependencies
2. **Testability**: Easy to mock ports for unit testing
3. **Flexibility**: Can swap adapters (e.g., switch from in-memory to database) without changing domain
4. **Clear boundaries**: Each layer has a specific responsibility

---

## 🚀 How to Run

### Requirements
- Java 21
- Gradle

### Run the Application

```bash
./gradlew bootRun
```

Or run `WorkshopApplication.java` from your IDE.

The API will be available at: `http://localhost:8080`

---

## 📡 API Endpoints

### 0. API Info
**GET** `/api`

Returns API metadata and available resources.

```bash
curl http://localhost:8080/api
```

**Response:**
```json
{
  "appName": "Santa's Workshop API",
  "version": "1.0.0",
  "currentTime": "2024-12-26T20:00:00",
  "availableResources": ["gifts", "elves", "deliveries"]
}
```

---

### 1. Gifts Resource

#### Create a Gift
**POST** `/api/gifts`

```bash
curl -X POST http://localhost:8080/api/gifts \
  -H "Content-Type: application/json" \
  -d '{
    "name": "LEGO Starship",
    "category": "TOY",
    "targetAge": 10
  }'
```

**Response:** `201 Created`
```json
{
  "id": 1,
  "name": "LEGO Starship",
  "category": "TOY",
  "targetAge": 10,
  "isWrapped": false,
  "status": "PENDING",
  "createdAt": "2024-12-26T20:00:00"
}
```

#### Get All Gifts
**GET** `/api/gifts`

**Query Parameters:**
- `status` (optional): PENDING, READY, LOADED, DELIVERED
- `category` (optional): TOY, BOOK, GADGET, CLOTHES, OTHER
- `wrapped` (optional): true/false

```bash
curl "http://localhost:8080/api/gifts?status=PENDING&category=TOY"
```

#### Get Gift by ID
**GET** `/api/gifts/{id}`

```bash
curl http://localhost:8080/api/gifts/1
```

#### Update Gift
**PUT** `/api/gifts/{id}`

```bash
curl -X PUT http://localhost:8080/api/gifts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "LEGO Starship",
    "category": "TOY",
    "targetAge": 10,
    "status": "READY"
  }'
```

#### Wrap a Gift
**PATCH** `/api/gifts/{id}/wrap`

```bash
curl -X PATCH http://localhost:8080/api/gifts/1/wrap
```

Sets `isWrapped` to `true`.

#### Delete Gift
**DELETE** `/api/gifts/{id}`

```bash
curl -X DELETE http://localhost:8080/api/gifts/1
```

**Response:** `204 No Content`

---

### 2. Elves Resource

#### Create an Elf
**POST** `/api/elves`

```bash
curl -X POST http://localhost:8080/api/elves \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Buddy",
    "skillLevel": "SENIOR"
  }'
```

**Skill Levels:** JUNIOR, MID, SENIOR

#### Get All Elves
**GET** `/api/elves`

```bash
curl http://localhost:8080/api/elves
```

#### Get Elf by ID
**GET** `/api/elves/{id}`

```bash
curl http://localhost:8080/api/elves/1
```

#### Assign Gift to Elf
**POST** `/api/elves/{elfId}/assign/{giftId}`

```bash
curl -X POST http://localhost:8080/api/elves/1/assign/1
```

**Business Rules:**
- Gift must exist
- Elf must exist
- Gift must NOT be DELIVERED

**Response:** `200 OK` with updated elf

#### Delete Elf
**DELETE** `/api/elves/{id}`

```bash
curl -X DELETE http://localhost:8080/api/elves/1
```

---

### 3. Deliveries Resource

#### Create a Delivery
**POST** `/api/deliveries`

```bash
curl -X POST http://localhost:8080/api/deliveries \
  -H "Content-Type: application/json" \
  -d '{
    "address": "12 Candy Cane Street, Snowtown",
    "recipientName": "Mina",
    "giftIds": [1, 2]
  }'
```

**Business Rules:**
- All gift IDs must exist
- Gifts must be READY or LOADED (not PENDING, not DELIVERED)
- On success: sets all gifts' status to LOADED

**Response:** `201 Created`

#### Get All Deliveries
**GET** `/api/deliveries`

**Query Parameters:**
- `status` (optional): PLANNED, IN_TRANSIT, DELIVERED, FAILED
- `recipientName` (optional): case-insensitive search

```bash
curl "http://localhost:8080/api/deliveries?status=PLANNED"
```

#### Update Delivery Status
**PATCH** `/api/deliveries/{id}/status`

```bash
curl -X PATCH http://localhost:8080/api/deliveries/1/status \
  -H "Content-Type: application/json" \
  -d '{"deliveryStatus": "DELIVERED"}'
```

**Business Rule:** If status is set to DELIVERED, all gifts in that delivery become DELIVERED.

---

## 🧪 Complete Test Workflow

```bash
# 1. Create two gifts
curl -X POST http://localhost:8080/api/gifts \
  -H "Content-Type: application/json" \
  -d '{"name":"LEGO Starship","category":"TOY","targetAge":10}'

curl -X POST http://localhost:8080/api/gifts \
  -H "Content-Type: application/json" \
  -d '{"name":"Teddy Bear","category":"TOY","targetAge":5}'

# 2. Update gifts to READY status
curl -X PUT http://localhost:8080/api/gifts/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"LEGO Starship","category":"TOY","targetAge":10,"status":"READY"}'

curl -X PUT http://localhost:8080/api/gifts/2 \
  -H "Content-Type: application/json" \
  -d '{"name":"Teddy Bear","category":"TOY","targetAge":5,"status":"READY"}'

# 3. Create an elf
curl -X POST http://localhost:8080/api/elves \
  -H "Content-Type: application/json" \
  -d '{"name":"Buddy","skillLevel":"SENIOR"}'

# 4. Assign gift to elf
curl -X POST http://localhost:8080/api/elves/1/assign/1

# 5. Create delivery (gifts become LOADED)
curl -X POST http://localhost:8080/api/deliveries \
  -H "Content-Type: application/json" \
  -d '{"address":"12 Candy Cane Street, Snowtown","recipientName":"Mina","giftIds":[1,2]}'

# 6. Mark delivery as delivered (gifts become DELIVERED)
curl -X PATCH http://localhost:8080/api/deliveries/1/status \
  -H "Content-Type: application/json" \
  -d '{"deliveryStatus":"DELIVERED"}'

# 7. Verify gifts are delivered
curl http://localhost:8080/api/gifts/1
curl http://localhost:8080/api/gifts/2
```

---

## 🔧 Technical Details

### Technologies Used
- **Java 21**
- **Spring Boot 3.2**
- **Gradle**
- **Spring Web** (REST API)
- **Spring Validation** (DTO validation)

### Storage
- **In-memory storage** using `ConcurrentHashMap`
- Data is reset on application restart
- Thread-safe for concurrent requests

### Validation
- Input validation using Jakarta Bean Validation annotations
- Global exception handling for consistent error responses

### Error Handling
- `404 Not Found` - Resource doesn't exist
- `400 Bad Request` - Validation errors
- `409 Conflict` - Business rule violations (e.g., assigning delivered gift)

---

## 📋 Features Implemented

✅ REST endpoints (GET/POST/PUT/PATCH/DELETE)  
✅ DTOs with validation (@Valid, @NotBlank, @Size, etc.)  
✅ Service/Controller layer separation  
✅ Hexagonal architecture (Ports & Adapters)  
✅ Error handling with proper HTTP status codes  
✅ In-memory storage (no database)  
✅ Filtering by status, category, wrapped state  
✅ Business logic enforcement (gift status transitions)  
✅ Global exception handler (@RestControllerAdvice)

---

## 🎓 Architecture Deep Dive

### Domain Layer (Core Business Logic)
**Location:** `com.workshop.domain`

- **Pure Java** - No Spring dependencies
- **Entities**: Gift, Elf, Delivery with business methods
- **Ports (Interfaces):**
    - **Input Ports** (`port/in`): Define what the application CAN DO (use cases)
    - **Output Ports** (`port/out`): Define what the application NEEDS (repositories)

### Application Layer (Use Case Orchestration)
**Location:** `com.workshop.application.service`

- Implements the input ports (use cases)
- Orchestrates domain logic
- Uses output ports (repository interfaces)
- Contains application-specific logic (not domain logic)

### Adapter Layer (External World)
**Location:** `com.workshop.adapter`

**Input Adapters** (`adapter/in/web`):
- REST Controllers - translate HTTP to use case calls
- DTOs - data transfer objects for request/response
- Mappers - convert between DTOs and domain entities

**Output Adapters** (`adapter/out/persistence`):
- Repository implementations
- In-memory storage using ConcurrentHashMap
- Implements the output ports (repository interfaces)

### Data Flow Example

```
HTTP Request
    ↓
Controller (GiftController)
    ↓
Mapper (GiftMapper) → converts DTO to Domain entity
    ↓
Use Case (CreateGiftUseCase interface)
    ↓
Application Service (GiftService) → implements use case
    ↓
Repository Port (GiftRepositoryPort interface)
    ↓
Repository Implementation (InMemoryGiftRepository)
    ↓
In-Memory Storage (ConcurrentHashMap)
    ↓
← return domain entity
    ↓
Mapper → converts Domain entity to DTO
    ↓
Controller → returns HTTP Response
```

---

## 👨‍💻 Author

Martin Cheshmedzhiev
Sirma Academy Student