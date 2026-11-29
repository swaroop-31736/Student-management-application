# PS031: EduPulse - Student Information & Academic Performance Management Platform

**EduPulse** is an institutional microservices platform designed to centralize student profiles, automate daily attendance logging, and evaluate academic transcript records across campuses.

---

## 🏛️ System Architecture

The platform follows a **Spring Cloud Microservices Architecture**:

```
                                  +---------------------+
                                  |   React Frontend    |
                                  |    (Port: 5173)     |
                                  +----------+----------+
                                             |
                                             | REST + JWT Bearer
                                             v
                                  +---------------------+
                                  |  Spring API Gateway |
                                  |    (Port: 8080)     |
                                  +----+---+---+---+----+
                                       |   |   |   |
                   +-------------------+   |   |   +--------------------+
                   |                       |   |                        |
                   v                       v   v                        v
        +--------------------+   +-------------+  +-------------+  +---------------+
        |    AUTH-SERVICE    |   |STUDENT-SRVC |  | ATTEND-SRVC |  | RESULT-SRVC   |
        |    (Port: 8081)    |   | (Port: 8082)|  | (Port: 8083)|  | (Port: 8084)  |
        | JWT / RBAC / SQL   |   | Demographics|  | Daily Logs  |  | Transcripts   |
        +--------------------+   +------+------+  +------+------+  +-------+-------+
                                        ^                ^                 |
                                        |                |   Feign Client  |
                                        +----------------+-----------------+
                                                |
                                                v
                                  +---------------------------+
                                  | Eureka Discovery Server   |
                                  |       (Port: 8761)        |
                                  +---------------------------+
```

---

## 🚀 Microservices Breakdown

| Service Name | Port | Description | Database / Key Tech |
|---|---|---|---|
| **`eureka-server`** | `8761` | Dynamic Service Registry & Heartbeat Discovery | Spring Cloud Netflix Eureka |
| **`api-gateway`** | `8080` | Unified Gateway, CORS handling & Load-balanced routing | Spring Cloud Gateway, Reactive LoadBalancer |
| **`auth-service`** | `8081` | JWT Auth, Role RBAC (`ADMIN`, `FACULTY`, `STUDENT`), BCrypt | Spring Security, JJWT, H2/JPA SQL |
| **`student-service`** | `8082` | Student profile records, departments, search & filters | Spring Data JPA, H2 SQL |
| **`attendance-service`**| `8083` | Classroom sessions, attendance trends & percentage audit | Spring Data JPA, OpenFeign, H2 SQL |
| **`result-service`** | `8084` | Multi-subject grades, SGPA/CGPA transcript calculation | Spring Data JPA, OpenFeign, H2 SQL |

---

## ⚡ Inter-Service Communication Flow
- **`Attendance Service -> Student Service`**: Uses OpenFeign to validate student existence before logging sessions.
- **`Result Service -> Student Service & Attendance Service`**:
  Aggregates complete 360-degree Institutional Student Dossiers at:
  `GET /api/results/student/{studentId}/comprehensive-report`
  combining demographics, classroom attendance percentages, examination eligibility (< 75%), and multi-semester grade points.

---

## 🎨 Design Aesthetics & User Interface
- **Monochromatic Grayscale Theme**: Clean black & white design (`#000000`, `#ffffff`, `#f4f4f5`, `#71717a`, `#09090b`).
- **Zero Distracting Gradients / Single Accent**: Professional, high-clarity typography with Inter and JetBrains Mono.
- **Dynamic Real-Time Data**: Zero hardcoded data; all entities are dynamically stored and queried from SQL JPA repositories.

---

## 🔑 Pre-Seeded Institutional Credentials

| Role | Username | Password | Purpose |
|---|---|---|---|
| **Administrator** | `admin` | `admin123` | Full access to users, system mesh, and student records |
| **Faculty** | `faculty` | `faculty123` | Mark attendance, record marks, and view academic reports |
| **Student** | `student` | `student123` | View personal attendance, transcript, and 360 dossier |

---

## 🛠️ How to Run Locally

### 1. Start Microservices Backend:
```bash
# Start all microservices in background
./scripts/start-all.sh

# Or start individually with Maven:
mvn spring-boot:run -pl eureka-server
mvn spring-boot:run -pl auth-service
mvn spring-boot:run -pl student-service
mvn spring-boot:run -pl attendance-service
mvn spring-boot:run -pl result-service
mvn spring-boot:run -pl api-gateway
```

### 2. Start React Frontend:
```bash
cd client
npm install
npm run dev
```

Visit: `http://localhost:5173`

### 3. Stop Microservices:
```bash
./scripts/stop-all.sh
```
