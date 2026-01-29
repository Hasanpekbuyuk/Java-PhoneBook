# ☕ Phone Book Application (Java Edition) - Project 2

This project is the **Java Spring Boot** version of the Phone Book application developed as part of a technical case study.
The existing **Vue.js** frontend architecture has been preserved, while the backend service has been successfully migrated from **ASP.NET Core to Java Spring Boot**.

---

## 🚀 Migration Overview

This project demonstrates the flexibility of a "Monorepo" structure by swapping the backend technology while keeping the frontend intact:

| Layer | Project 1 (Previous) | Project 2 (Current) |
| :--- | :--- | :--- |
| **Backend** | .NET 8 (C#) | **Java 21 (Spring Boot)** |
| **ORM** | Entity Framework | **Hibernate (Spring Data JPA)** |
| **Frontend** | Vue.js 3 | **Vue.js 3 (Unchanged)** |
| **Database** | PostgreSQL | **PostgreSQL** |

---

## 🛠️ Tech Stack

* **Language:** Java 21 (OpenJDK)
* **Framework:** Spring Boot 3.x
* **Database:** PostgreSQL (Supabase Cloud)
* **Key Dependencies:**
    * `Spring Web` (RESTful API)
    * `Spring Data JPA` (Data Access Layer)
    * `Lombok` (Boilerplate code reduction)
    * `PostgreSQL Driver`

---

## ⚙️ Setup & Execution

Follow these steps to run the project locally.

### 1. Backend (Java Server)
Navigate to the server directory and run the application using Maven Wrapper:

```bash
cd Server
./mvnw spring-boot:run
