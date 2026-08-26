# ⚡ Enterprise REST Assured API & Microservices Automation Framework

[![Build Status](https://img.shields.io/badge/Build-Passing-brightgreen?style=for-the-badge&logo=githubactions)](https://github.com/shreya0915/Rest-Assured-API-Automation/actions)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![REST Assured](https://img.shields.io/badge/REST_Assured-5.4.0-3776AB?style=for-the-badge&logo=postman&logoColor=white)](https://rest-assured.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10.2-FF7F00?style=for-the-badge&logo=testng&logoColor=white)](https://testng.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

A scalable, production-ready **REST API & Microservices Automation Framework** engineered with **Java, REST Assured, TestNG, and Jackson POJO Data Models**. Features **JSON Schema Validation**, **Request/Response Specifications**, full **CRUD operations**, **Authentication Token workflows**, and automated **GitHub Actions CI/CD** pipelines.

---

## 🏗️ Architecture & Framework Highlights

- **POJO Serialization & Deserialization:** Strong typing using Jackson annotations (`@JsonInclude`, `@JsonIgnoreProperties`) for payload handling.
- **JSON Schema Validation:** Automated JSON Schema compliance validation against Draft-07 contracts.
- **Request & Response Specification Builders:** Reusable spec builders with automated header, URI, and status logging.
- **Comprehensive API Coverage:** Full CRUD lifecycle tests (`GET`, `POST`, `PUT`, `DELETE`) and auth/token validation (`200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`).
- **Interactive ExtentReports:** Custom TestNG listeners generating HTML execution dashboards with request metadata.
- **CI/CD Integration:** Automated headless execution via GitHub Actions on every `push` and `pull_request`.

```mermaid
graph TD
    A[TestNG XML Runner] --> B[API Test Classes]
    B --> C[BaseTest & ConfigReader]
    B --> D[RequestResponseSpecs - Headers & URI]
    B --> E[POJO Request Serialization - Jackson]
    E --> F[REST Assured HTTP Client]
    F --> G[Target API Endpoints]
    G --> H[JSON Response Payload]
    H --> I[POJO Deserialization & Assertions]
    H --> J[JSON Schema Validation]
    A --> K[ExtentReportListener]
    K --> L[Interactive HTML Reports / CI Artifacts]
```

---

## 📁 Directory Structure

```text
Rest-Assured-API-Automation/
├── .github/
│   └── workflows/
│       └── api-tests.yml             # GitHub Actions CI/CD Workflow
├── src/
│   ├── main/
│   │   ├── java/com/api/
│   │   │   ├── endpoints/
│   │   │   │   └── Routes.java       # Centralized API route constants
│   │   │   ├── listeners/
│   │   │   │   └── ExtentReportListener.java # Custom ExtentReports test listener
│   │   │   ├── pojo/
│   │   │   │   ├── AuthRequest.java  # POJO for login/register payloads
│   │   │   │   ├── AuthResponse.java # POJO for auth tokens
│   │   │   │   ├── UserRequest.java  # POJO for user creation/updates
│   │   │   │   └── UserResponse.java # POJO for user response parsing
│   │   │   └── specs/
│   │   │       └── RequestResponseSpecs.java # Reusable request/response builders
│   │   └── resources/
│   │       ├── config.properties     # Base URIs and timeouts
│   │       └── schemas/
│   │           ├── user-schema.json       # JSON Schema contract for single user
│   │           └── users-list-schema.json # JSON Schema contract for user list
│   └── test/
│       ├── java/com/api/
│       │   ├── base/
│       │   │   └── BaseTest.java          # Test setup & configuration
│       │   └── tests/
│       │       ├── UserCrudTests.java     # Full CRUD & Schema tests
│       │       └── AuthAndNegativeTests.java # Token auth & 400 Bad Request tests
│       └── resources/
│           └── testng.xml                 # TestNG suite runner
├── pom.xml                                # Maven dependencies & surefire plugins
└── README.md
```

---

## 🧪 API Endpoints Covered

| Method | Endpoint | Description | Expected Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/users?page=2` | Retrieve paginated users list + JSON Schema validation | `200 OK` |
| `GET` | `/api/users/2` | Retrieve single user details + Schema validation | `200 OK` |
| `GET` | `/api/users/999` | Non-existent user query (Negative test) | `404 Not Found` |
| `POST` | `/api/users` | Create user with serialized POJO payload | `201 Created` |
| `PUT` | `/api/users/2` | Update existing user details | `200 OK` |
| `DELETE` | `/api/users/2` | Delete user and verify response | `204 No Content` |
| `POST` | `/api/register` | Register new user and retrieve auth token | `200 OK` |
| `POST` | `/api/register` | Missing password registration attempt | `400 Bad Request` |
| `POST` | `/api/login` | Authenticate user and verify token | `200 OK` |
| `POST` | `/api/login` | Missing password login attempt | `400 Bad Request` |

---

## 🚀 How to Run Tests Locally

```bash
# Execute entire API test suite
mvn clean test
```

---

## 📊 Viewing Test Reports

- **ExtentReports Dashboard:** Open `test-output/ExtentReport.html` in any browser to view detailed execution graphs and step logs.
- **Surefire Test Reports:** Open `target/surefire-reports/index.html`.

---

## 🤖 Continuous Integration (GitHub Actions)

Every commit pushed to `main` automatically triggers the `.github/workflows/api-tests.yml` pipeline:
1. Spawns an Ubuntu runner with JDK 17.
2. Executes all REST Assured API tests via Maven.
3. Automatically publishes test execution reports as downloadable artifacts.

---

## 👩‍💻 Author
- **Shreya Mattewada** - [LinkedIn](https://www.linkedin.com/in/shreya-mattewada-5877b2213/) • [GitHub](https://github.com/shreya0915)
