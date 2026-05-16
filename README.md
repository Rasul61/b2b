# 🛡️ Multi-Tenant API Management Platform

A secure and lightweight backend system built with **Java 21** and **Spring Boot**. This platform allows different companies to register, manage their internal projects, and securely connect external applications using two types of authentication: JWT and API Keys.

---

## ✨ Features

* **Data Isolation (Multi-Tenancy):** Every company can see only its own data. All database queries are automatically filtered using `company_id`.
* **Two Ways to Log In:**
  * **JWT (Tokens):** For company administrators who log in through the user interface.
  * **API Keys:** For connecting external systems and software. Keys are securely encrypted in the database using **BCrypt**.
* **Role-Based Access:** Strict control over who can call which API endpoints (supports `SUPER_ADMIN`, `ADMIN`, and `API_USER`).
* **Stateless and Fast:** The server doesn't store user sessions in memory (`SessionCreationPolicy.STATELESS`), making the app fast and easily scalable.

---

## 🏗 How It Works (Security Flow)

1. A request comes in with either a **JWT Token** or an **X-API-KEY** header.
2. Custom security filters (`JwtAuthenticationFilter` and `ApiKeyFilter`) check if the credentials are valid.
3. If everything is correct, Spring Security remembers the user's roles and their `companyId` for the duration of that single request.
4. The service layers use this `companyId` to fetch or save data safely.

---

## 🛠 Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 3.x (Spring Security, Spring Data JPA)
* **Database:** PostgreSQL
* **Libraries:** Lombok

---

## 🚦 Main API Endpoints

* `POST /api/v1/auth/register` — Register a new company and its main admin. *(Public)*
* `POST /api/v1/auth/login` — Log in as an admin and get a JWT token. *(Public)*
* `GET /api/v1/projects` — Get all projects for the authenticated company. *(Requires JWT or API Key)*
* `POST /api/v1/api-keys` — Generate a new API key for external integrations. *(Requires JWT Admin)*
