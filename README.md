# Reservation Management System

This project is a **Reservation Management System** built using **Spring Boot**.  
It is divided into two services:

- **Reservation Management - Write Service**  
  Responsible for handling **commands** (create, pay, cancel) and publishing events.
- **Reservation Management - Read Service**  
  Responsible for **querying** reservation data, handling incoming events from RabbitMQ and .
  sending emails.
---

## Architecture Overview
[ Client ]
↓
[ Write Service (Command API) ]
↓ emits events via RabbitMQ
[ RabbitMQ Exchange: x.reservation ]
↓
[ Read Service (Event Consumers) ]
↓
[ Database Read Model ]


- **CQRS Pattern:** Separation of Command (write) and Query (read) models.
- **Event-Driven Communication:** The write service emits domain events, which the read service consumes asynchronously via **RabbitMQ**.
- **Data Synchronization:** The read service updates its local read database based on received events.

---

## Project Modules

### 🖊️ Reservation Management Write Service
Located under:  
`reservation-management-write`

#### Responsibilities:
- Handle **commands**:
    - Create reservation
    - Pay for reservation
    - Cancel reservation
- Emit **domain events** to RabbitMQ (`x.reservation` exchange)

#### Main Components:
| Component | Description |
|------------|-------------|
| `ReservationServiceImpl` | Core business logic for reservations |
| `ReservationWriteRepository` | JPA repository for write-side persistence |
| `RabbitTemplate` | Publishes events to RabbitMQ |
| `ReservationWriteController` | REST API for commands |
| `GlobalExceptionHandler` | Centralized error handling |

#### Exposed Endpoints:
| Method | Endpoint | Description |
|--------|-----------|-------------|
| `POST` | `/reservations` | Create a new reservation |
| `POST` | `/reservations/{id}/pay` | Pay for a reservation |
| `POST` | `/reservations/{id}/cancel` | Cancel a reservation |

#### Event Exchange:
| Exchange | Routing Key | Queue |
|-----------|--------------|-------|
| `x.reservation` | `reservation.created` | `q.reservation.created` |
| `x.reservation` | `reservation.paid` | `q.reservation.paid` |
| `x.reservation` | `reservation.cancelled` | `q.reservation.cancelled` |

---

### Reservation Management Read Service
Located under:  
`reservation-management-read`

#### Responsibilities:
- Consume reservation events from RabbitMQ.
- Update read-side data projections.
- Provide query endpoints for clients.

#### Main Components:
| Component | Description |
|------------|-------------|
| `RabbitService` | Handles event messages from RabbitMQ |
| `ReservationServiceImpl` | Provides read operations |
| `ReservationReadRepository` | JPA repository for read-side data |
| `EmailServiceImpl` | Sends email notifications upon status changes |

#### Exposed Endpoints (example):
| Method | Endpoint | Description |
|--------|-----------|-------------|
| `GET` | `/reservations/{id}` | Get reservation details |
| `GET` | `/reservations/client/{email}` | List all reservations for a client |

---

## RabbitMQ Configuration

Both services must connect to the same RabbitMQ broker.

### Exchange & Queues
| Exchange | Type | Durable | Description |
|-----------|------|----------|-------------|
| `x.reservation` | `topic` | ✅ | Main exchange for reservation events |

| Queue | Binding Key | Purpose |
|--------|--------------|----------|
| `q.reservation.created` | `reservation.created` | Handles reservation creation |
| `q.reservation.paid` | `reservation.paid` | Handles reservation payment |
| `q.reservation.cancelled` | `reservation.cancelled` | Handles reservation cancellation |
