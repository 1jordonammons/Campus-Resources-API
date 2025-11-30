

# **Campus Resources API  **

A simple Spring Boot REST API that exposes **read-only campus resources** (tutoring, labs, advising, etc.) using **in-memory data** — no database.
This is Part 1 of a multi-phase project where future parts will add creation, updates, and detail DTOs.

---

## 🚀 **Features (Part 1)**

* **GET /api/resources** – list all campus resources
* Optional filters:

  * `category=` (Tutoring, Advising, Lab, etc.)
  * `q=` (search name or tags, case-insensitive)
* **GET /api/resources/{id}** – fetch a single resource by ID
* In-memory data only (HashMap + ArrayList)
* Constructor-based dependency injection (Controller → Service → Store)
* Logging at:

  * Startup (number of seeded resources)
  * Each request (path + filters)
* Includes **MockMvc tests** for list + detail endpoints.

---

## 📦 **Project Structure**

```
src/main/java/edu/famu/cop3060/resources
│   CampusResourcesApiApplication.java
│
├── controller/
│     ResourcesController.java
│
├── service/
│     ResourcesService.java
│
├── store/
│     InMemoryResourceStore.java
│
└── dto/
      ResourceDTO.java
```

---

## 🛠 **Prerequisites**

* **Java 17+**
* **Maven 3.8+**
* IntelliJ IDEA (recommended, but optional)

---

## ▶️ **How to Run**

From the project root:

```bash
mvn spring-boot:run
```

If successful, you’ll see logs like:

```
Seeded 7 resources into InMemoryResourceStore
Tomcat started on port 8080
Started CampusResourcesApiApplication
```

API will be available at:

```
http://localhost:8080/api/resources
```

---

## 📡 **Sample Requests**

### 1️⃣ List all resources

```bash
curl http://localhost:8080/api/resources
```

### 2️⃣ Filter by category

```bash
curl "http://localhost:8080/api/resources?category=Tutoring"
```

### 3️⃣ Search by keyword (name or tags)

```bash
curl "http://localhost:8080/api/resources?q=cs"
```

### 4️⃣ Combined filters

```bash
curl "http://localhost:8080/api/resources?category=Lab&q=linux"
```

### 5️⃣ Get a single resource

```bash
curl http://localhost:8080/api/resources/cs-tutoring
```

---

## 🧪 **Running Tests**

Use Maven:

```bash
mvn test
```

This runs the included MockMvc tests:

* List endpoint returns 200 and at least the seeded number of items
* Detail endpoint returns the correct name for a known ID
* (Optional) Filtering test

---

## 📘 **Design Summary**

* **DTO only**: All responses return `ResourceDTO` to avoid leaking internal structures.
* **Service layer** handles filtering logic.
* **Store layer** seeds 5–10 resources using:

  * `Map<String, ResourceDTO> byId`
  * `List<ResourceDTO> all`
* Filters use Java Streams with case-insensitive matching.
* **No database, no JPA, no repositories** — only memory.

---

