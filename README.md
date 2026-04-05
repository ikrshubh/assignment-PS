🎬 Movie Ticket Booking Platform 

The implementation of current app aims to achieve the functionalities of a movie booking system keeping in mind multiple use cases. It uses Java, Spring Boot, Maven and H2.

✅ Highlights
- Architecture (Client -> Controller -> Service -> Repository -> DB) Layers
- Domain modelling 
- Handles booking flow
- Swagger UI for API exploration
- H2 in-memory profile for fast local runs

🧰 Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- H2 (dev profile)
- Maven

🎯 Objectives Covered
- Theatre Partner Onboarding
  - Register on the platform
  - Add theatres in different cities
  - Add screens to theatres
  - Create movie shows
  - Digitally manage inventory
- End Customer Experience
  - Browse movies by city
  - View available shows
  - See seat availability
  - Book tickets in advance

🏗️ High-Level Architecture
- Client (Postman / UI)
  - Controller Layer
    - Service Layer (Business Logic)
      - Repository Layer (JPA)
        - Database (PostgreSQL / H2)

🧩 Domain Model
- Partner
  - id, name, email, contactNumber, active
- Theatre
  - id, name, city, partner (ManyToOne)
- Screen
  - id, name, totalSeats, theatre (ManyToOne)
- Movie
  - id, name, language, genre, durationMinutes
- Show
  - id, showDate, showTime, price, movie (ManyToOne), screen (ManyToOne)
  - Seats are generated automatically when a show is created
- Seat
  - id, seatNumber, status (AVAILABLE / BOOKED), show (ManyToOne)
- Booking
  - id, userEmail, totalAmount, show (ManyToOne)

📐 LLD Architecture / Design
- Layering: Controller → Service → Repository (separation of concerns)
- Transaction boundaries at Service layer for booking flow
- Entity relationships modeled with JPA (ManyToOne between Partner/Theatre/Screen/Show/Booking)
- Seat inventory generated per Show based on Screen capacity

LLD Diagram (Mermaid)
```mermaid
flowchart LR
  subgraph App_Layers
    C[Controller] --> S[Service]
    S --> R[Repository]
    R --> DB[(PostgreSQL / H2)]
  end

  subgraph Domain_Model
    Partner --> Theatre
    Theatre --> Screen
    Movie --> Show
    Screen --> Show
    Show --> Seat
    Show --> Booking
  end
```

🔌 API Endpoints

Partners
- POST /partners
  {
    "name": "PVR-INOX Group",
    "email": "pvr-inox@gmail.com",
    "contactNumber": "9876543210"
  }
- GET /partners
- GET /partners/{id}
- DELETE /partners/{id}

Theatres
- POST /theatres
  {
    "name": "PVR Vega City",
    "city": "Bangalore",
    "partner": { "id": 1 }
  }
- GET /theatres
- GET /theatres/{id}
- DELETE /theatres/{id}

Screens
- POST /screens
  {
    "name": "Screen 1",
    "totalSeats": 70,
    "theatre": { "id": 1 }
  }
- GET /screens
- GET /screens/{id}
- DELETE /screens/{id}

Movies
- POST /movies
  {
    "name": "Dhurandhar",
    "language": "Hindi",
    "genre": "Spy-Thriller",
    "durationMinutes": 210
  }
- GET /movies
- GET /movies/{id}
- DELETE /movies/{id}

Shows
- POST /shows
  {
    "movie": { "id": 1 },
    "screen": { "id": 1 },
    "showDate": "2026-04-10",
    "showTime": "12:30:00",
    "price": 250
  }
- GET /shows
- GET /shows/{id}
- DELETE /shows/{id}

Bookings
- POST /booking
  {
    "showId": 1,
    "userEmail": "shubham@example.com",
    "seatNumbers": ["S4", "S5"]
  }

📜 API Contracts (Summary)
- Content-Type: application/json
- Success responses: 200/201 with JSON payload
- Error responses: 400 (validation), 404 (not found), 409 (seat already booked), 500 (server error)
- Common fields:
  - id (long), name (string), city (string), email (string)
  - showDate (yyyy-MM-dd), showTime (HH:mm:ss), price (number)
  - seatNumbers (array of strings), status (AVAILABLE / BOOKED)

🧠 Design Decisions
- Layered Architecture
  - Separation of concerns for maintainability
- Automatic Seat Allocation
  - Seats are generated based on screen capacity when a show is created
- Transactional Booking
  - Booking operations are wrapped in transactions to avoid partial updates

🧩 Design Patterns (Where Applicable)
- Layered Architecture (Controller → Service → Repository)
- Repository Pattern (Spring Data JPA)
- Adapter Pattern (payment gateway integrations)

📈 Non-Functional Considerations
- Scalability
  - Horizontal scaling 
  - Autoscaling policies
  - Redis can be added (TTL + cache invalidation)
  - sharding by theatre/city
  - Rate limiting
  - Event driven pipeline
- Availability
  - Multi Availability zone deployment
  - Health probes
  - Blue Green or Canary deployments
  - DB failover configuration
  - Circuit breaker
  - decouple tasks to queue based configuration
- Security (Design-Level)
  - JWT-based authentication
  - RBAC
  - Input validation 
- Payment Integration (Design-Level)
  - multiple payment gateways
  - Confirm booking on success
  - Release seats on failure
  - Payment reconciliation
  - Async mails/notification
  - Adapter design pattern

▶️ How to Run

Option A: In-memory H2 (quick start)
- Run:
  ./mvnw spring-boot:run -Dspring-boot.run.profiles=h2
- Run on a specific port (example 8080):
  ./mvnw spring-boot:run -Dspring-boot.run.profiles=h2 -Dserver.port=8080
- Stop:
  Press Ctrl+C in the terminal where the app is running

Option B: PostgreSQL
- Create database:
  create database bookingdb;
- Verify or update `src/main/resources/application.yml`:
  spring.datasource.url=jdbc:postgresql://localhost:5432/bookingdb
  spring.datasource.username=postgres
  spring.datasource.password=postgres
  spring.jpa.hibernate.ddl-auto=update
- Run:
  ./mvnw spring-boot:run
- Run on a specific port (example 8080):
  ./mvnw spring-boot:run -Dserver.port=8080
- Stop:
  Press Ctrl+C in the terminal where the app is running

📍 App URLs
- Root:
  GET /
  {
    "status": "ok",
    "message": "Movie Ticket Booking APP is running",
    "docs": "/swagger-ui/index.html"
  }
- Swagger UI:
  http://localhost:8080/swagger-ui.html
  http://localhost:8080/swagger-ui/index.html
- Base URL:
  http://localhost:8080
