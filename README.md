# Salon Booking System – Microservices Based Full Stack Application

A production-grade **Salon Booking System** built with **Spring Boot Microservices + React**, designed to simulate real-world scalable enterprise architecture.

This platform enables:
- Customers to search salons, filter services, and book appointments
- Salon owners to manage services and bookings
- Admins to monitor and manage the entire platform
- Secure online payments via Stripe & Razorpay
- Real-time notifications using WebSockets
- Reviews and ratings system
- OAuth2 secure authentication with Keycloak

---

# Features

## Customer Module
- Search salons by category/location
- Filter services
- Book appointments online
- View booking history
- Make secure online payments

## Salon Owner Module
- Manage salon profile
- Add/update/delete services
- Accept or reject bookings
- Track appointment schedules

## Admin Module
- Manage platform users
- Monitor salons and bookings
- Oversee payments and reports

## Authentication & Security
- OAuth2 + JWT Authentication
- Centralized Keycloak Authentication Server
- Role-based Access Control

## Payment Integration
- Stripe Gateway
- Razorpay Gateway

## Real-Time Communication
- Live booking notifications
- WebSocket-based updates

## Review System
- Customer ratings
- Feedback and reviews

---

# Microservices Architecture

This system is built using scalable distributed microservices:

- API Gateway
- Eureka Service Discovery
- 9 Independent Microservices
- RabbitMQ Asynchronous Messaging
- OpenFeign Inter-service Communication
- Centralized Keycloak Authentication

### Microservices Included:
1. User Service
2. Salon Service
3. Booking Service
4. Payment Service
5. Notification Service
6. Review Service
7. Admin Service
8. Gateway Service
9. Authentication Service

---

# Tech Stack

## Backend
- Spring Boot
- Spring Cloud
- Spring Security
- Spring Data JPA
- Hibernate
- RabbitMQ
- Eureka Server
- OpenFeign
- Keycloak
- JWT
- WebSockets
- Stripe API
- Razorpay API
- MySQL

## Frontend
- React.js
- Redux Toolkit
- Tailwind CSS
- Axios

## DevOps
- Docker
- Docker Compose

---

# System Architecture

```bash
Client Request
     ↓
API Gateway
     ↓
Eureka Discovery Server
     ↓
---------------------------------
| User Service                  |
| Salon Service                 |
| Booking Service               |
| Payment Service               |
| Review Service                |
| Notification Service          |
| Admin Service                 |
| Auth Service                  |
---------------------------------
     ↓
RabbitMQ / MySQL / Keycloak
