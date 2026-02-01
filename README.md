# 🚕 Ride-Booking-Backend (Spring Boot REST API)

Hi, I built this project to gain a **clear and practical understanding of Spring Boot REST APIs integrated with Hibernate ORM**, implementing **Rider, Driver, and Ride management** using a clean layered architecture.

This project demonstrates how data flows from the **controller layer to the database and back** using **Spring Data JPA / Hibernate**, without writing manual SQL queries, following proper REST and MVC principles.

<br>

The project is designed to help learners clearly understand:

- Spring Boot REST request handling  
- DTO based API contracts  
- Hibernate ORM integration  
- Controller → Service → Repository flow  
- Real-world backend architecture  

<br><br>

---

## Project Overview

This is a **Spring Boot backend application** that supports an **Uber-like Ride Booking system**.

The system allows:

- Riders to register and book rides  
- Drivers to register and manage availability  
- Rides to be accepted, completed, or cancelled  
- Riders to view ride history  

The goal of this project is **learning through hands-on implementation**, focusing on clean REST design and service-layer business logic.

<br>

---

## Technologies Used

<li>Java</li>
<li>Spring Boot</li>
<li>Spring Web</li>
<li>Spring Data JPA</li>
<li>Hibernate ORM</li>
<li>Lombok</li>
<li>REST APIs</li>
<li>MySQL / H2</li>
<li>Maven</li>

<br>

---

## What I Learned From This Project

<li>Spring Boot REST request–response lifecycle</li>
<li>Controller, Service, Repository separation</li>
<li>DTO to Entity mapping</li>
<li>Database operations using Spring Data JPA</li>
<li>Automatic table creation using Hibernate</li>
<li>Request handling using <code>@RequestBody</code></li>
<li>Path variables using <code>@PathVariable</code></li>
<li>Query parameters using <code>@RequestParam</code></li>
<li>Response handling using <code>ResponseEntity</code></li>
<li>Clean layered architecture implementation</li>

<br>

---

## Application Architecture

The project follows a **standard layered architecture**:

<li>Controller Layer – Handles HTTP requests and responses</li>
<li>Service Layer – Contains business logic</li>
<li>Repository Layer – Handles database operations</li>
<li>Entity Layer – Maps Java objects to database tables</li>
<li>DTO Layer – API request and response contracts</li>

<br>

---

## Application Flow

Ride Booking Flow:

Client → Controller → Service → Repository → Hibernate → Database

This flow ensures:

- Clear separation of concerns  
- Maintainable and scalable code  
- Clean REST architecture  

<br>

---

## Modules Implemented

### Rider Module

<li><b>Create</b> – Register Rider</li>
<li><b>Read</b> – Fetch Rider by ID</li>
<li><b>Update</b> – Update Rider details</li>
<li><b>Delete</b> – Remove Rider</li>

---

### Driver Module

<li><b>Create</b> – Register Driver</li>
<li><b>Read</b> – Fetch Driver by ID</li>
<li><b>Update</b> – Update Driver availability</li>
<li><b>Delete</b> – Remove Driver</li>

---

### Ride Module

<li><b>Create</b> – Book Ride</li>
<li><b>Read</b> – Fetch Ride by ID</li>
<li><b>Status Update</b> – ACCEPTED / COMPLETED / CANCELLED</li>
<li><b>Cancel Ride</b></li>
<li><b>Rider History</b> – Get all rides of a rider</li>

<br>

---


## Key Concepts Implemented

<li>RESTful API design</li>
<li>DTO API contracts</li>
<li>ResponseEntity handling</li>
<li>Dependency Injection</li>
<li>Service-level business logic</li>
<li>Hibernate ORM mapping</li>
<li>Lombok constructor injection</li>

<br>

---

## Configuration Details

<li>Database configuration in <b>application.properties</b></li>
<li>Entities mapped using Hibernate annotations</li>
<li>Spring Data JPA manages CRUD operations</li>
<li>Controllers expose REST endpoints</li>

<br>

---

## How to Run the Project

<li>Clone repository</li>
<li>Open in IntelliJ / Eclipse / STS</li>
<li>Configure database in <b>application.properties</b></li>
<li>Run main Spring Boot class</li>
<li>Test APIs using Postman</li>

<br>

---

## Key Highlights

<li>Spring Boot REST Backend</li>
<li>No manual SQL queries</li>
<li>DTO-based architecture</li>
<li>Interview-ready project</li>
<li>Real-world Ride Booking flow</li>

<br>

---

## Future Improvements

<li>JWT Authentication</li>
<li>Role Based Access</li>
<li>Payment Integration</li>
<li>Driver Location Tracking</li>
<li>Swagger Documentation</li>
<li>Microservices Migration</li>

<br>

---

## Author

<b>Banti</b>  
Java Backend Developer  
Spring Boot | REST APIs | Hibernate  

If you find this project helpful, feel free to star the repository ⭐


