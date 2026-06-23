# Data Server

A backend application built with **Spring Boot** and Java, designed for secure data management, user authentication, and high performance.

---

## 🛠️ Tech Stack

* **Language:** Java 25
* **Framework:** Spring Boot 4.1.0 / Spring Framework 7
* **Security:** Spring Security (featuring strong **Argon2** password hashing)
* **Database & ORM:** PostgreSQL & Hibernate (Spring Data JPA)
* **Object Mapping:** MapStruct 1.6.3
* **Utilities:** Lombok, Bucket4j (for Rate Limiting), Bouncy Castle

---

## 🚀 Key Features

* **Custom Authentication:** Integrated Spring Security architecture utilizing a custom `UserDetailsService`.
* **Advanced Hashing:** Secure password protection using the **Argon2** algorithm to mitigate GPU-based brute-force attacks.
* **Rate Limiting:** A custom servlet filter powered by `Bucket4j` to prevent abuse and brute-force attempts on sensitive endpoints (e.g., Auth/Login routes).
* **Query Optimization:** Efficient database interaction using optimized JPQL (`LEFT JOIN FETCH`) to eliminate the $N+1$ query problem when loading user roles.

---

## 📋 Prerequisites

* **Java 25** (installed and configured, e.g., via SDKMAN!).
* **PostgreSQL** instance running and accessible.
* **Gradle** build tool.

---

## ⚙️ Setup & Installation

### 1. Database Configuration
Update your database connection credentials in the `src/main/resources/application.properties` file:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/db_next
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update