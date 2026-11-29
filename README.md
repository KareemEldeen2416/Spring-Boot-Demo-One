# Spring-Boot-Demo-One

A Spring Boot training demo project (`Spring-Boot-Demo`) exploring core Spring Boot and Spring Framework concepts—including Inversion of Control (IoC), Dependency Injection (DI), component scanning, Java-based `@Configuration` / `@Bean` wiring, `@Primary` and `@Qualifier` resolution, bean lifecycle hooks, lazy initialization, externalized configuration, Spring Boot Actuator, and Spring Security.

---

## Tech Stack

| Component | Version / Details |
| :--- | :--- |
| **Language** | Java `25` |
| **Framework** | Spring Boot `4.1.2` |
| **Build Tool** | Maven (with included Maven Wrapper `mvnw` / `mvnw.cmd`) |
| **Artifact** | `com.kareemeldeen:Spring-Boot-Demo:0.0.1-SNAPSHOT` |
| **Starters & Modules** | `spring-boot-starter-webmvc`, `spring-boot-starter-actuator`, `spring-boot-starter-security`, `spring-boot-devtools`, `spring-boot-starter-webmvc-test` |

---

## Project Structure

```text
Spring-Boot-Demo-One/
├── README.md
├── Spring-Boot-Demo.zip
└── Spring-Boot-Demo/
    ├── HELP.md
    ├── mvnw
    ├── mvnw.cmd
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/com/kareemeldeen/Spring_Boot_Demo/
        │   │   ├── SpringBootDemoApplication.java
        │   │   ├── configuration/
        │   │   │   └── EngineerConfig.java
        │   │   ├── engineers/
        │   │   │   ├── Engineer.java
        │   │   │   ├── CommunicationEngineer.java
        │   │   │   ├── ControlEngineer.java
        │   │   │   ├── MedicalEngineer.java
        │   │   │   └── SoftwareEngineer.java
        │   │   └── rest/
        │   │       └── DemoRestController.java
        │   └── resources/
        │       └── application.properties
        └── test/
            └── java/com/kareemeldeen/Spring_Boot_Demo/
                └── SpringBootDemoApplicationTests.java
```

---

## Key Concepts Demonstrated

### 1. Application Entry Point
`SpringBootDemoApplication` is annotated with `@SpringBootApplication` inside `com.kareemeldeen.Spring_Boot_Demo`, enabling auto-configuration and component scanning across all subpackages (`configuration`, `engineers`, and `rest`).

### 2. IoC & Bean Definitions (`engineers/` & `configuration/`)
All domain classes implement the `Engineer` interface (`String getJob()`):

- **`ControlEngineer`** (`@Component`, `@Primary`)  
  Marked as the primary default `Engineer` bean when no `@Qualifier` is specified.  
  `getJob()` returns: `"Responsible for managing a factory, creating a software for its machine, maintain its hardware part!"`
- **`CommunicationEngineer`** (`@Component`)  
  Demonstrates bean lifecycle callbacks with `@PostConstruct` (`prepare()`) and `@PreDestroy` (`getNormal()`).  
  `getJob()` returns: `"Responsible for setting up networking assets!"`
- **`SoftwareEngineer`** (`@Component`)  
  A standard Spring-managed component.  
  `getJob()` returns: `"Creating software solutions including backend, and frontend technology stacks!"`
- **`MedicalEngineer`** (Plain Java class configured via `@Bean`)  
  Not annotated with `@Component`; instead, it is instantiated and exposed as a Spring bean named `"medicalEngineer"` in `EngineerConfig` (`@Configuration`). Also uses `@PostConstruct` (`getDesign()`) and `@PreDestroy` (`createdDevice()`).  
  `getJob()` returns: `"Responsible for medical devices implementation"`

### 3. Dependency Injection & Externalized Properties (`DemoRestController`)
`DemoRestController` (`@RestController` mapped to `/engineers`) demonstrates:

- **Setter Injection with `@Qualifier`**: Injects the `Engineer` dependency via `@Autowired` on `setEngineer(@Qualifier("medicalEngineer") Engineer engineer)` (a commented-out constructor injection block is also included in the class for reference).
- **Property Injection with `@Value`**: Reads `engineer.name` and `engineer.department` directly from `application.properties`.

### 4. Bean Lifecycle & Lazy Initialization
`spring.main.lazy-initialization=true` is enabled globally in `application.properties`, deferring bean instantiation until a bean is requested. Constructor logs, `@PostConstruct`, and `@PreDestroy` messages are printed to standard output to trace bean creation, initialization, and shutdown.

### 5. Security & Actuator Monitoring
- **Spring Security** (`spring-boot-starter-security`) secures the web endpoints using HTTP Basic authentication with credentials defined in `application.properties`.
- **Spring Boot Actuator** (`spring-boot-starter-actuator`) exposes all web actuator endpoints (`management.endpoints.web.exposure.include=*`) along with custom `info.app.*` metadata.

---

## Configuration (`application.properties`)

| Property | Value | Purpose |
| :--- | :--- | :--- |
| `spring.application.name` | `Spring-Boot-Demo` | Application name |
| `server.port` | `3030` | Embedded server port |
| `engineer.name` | `KareemEldeen` | Custom property injected into `DemoRestController` |
| `engineer.department` | `Computer Science and Engineering (CSE)` | Custom property injected into `DemoRestController` |
| `spring.main.lazy-initialization` | `true` | Enables global lazy bean initialization |
| `management.endpoints.web.exposure.include` | `*` | Exposes all Actuator web endpoints |
| `info.app.name` | `Training Demo` | Application name exposed under Actuator `/info` |
| `info.app.description` | `A training demo on Java Spring Boot course from section 1 until section 4 which includes (Spring Overview,Spring Core,Spring Hibernate/JPA CRUD, REST CRUD APIs)` | Application description metadata |
| `spring.security.user.name` | `engineer` | Basic auth username |
| `spring.security.user.password` | `cse` | Basic auth password |

---

## Prerequisites

- **JDK 25** installed and configured on `PATH` / `JAVA_HOME`
- Maven is not required to be installed globally because the project includes the Maven Wrapper (`mvnw` / `mvnw.cmd`).

---

## Getting Started

All Maven commands should be run from the `Spring-Boot-Demo` directory:

```bash
cd Spring-Boot-Demo
```

### Build and Run

**Windows (PowerShell / CMD):**
```powershell
.\mvnw.cmd spring-boot:run
```

**macOS / Linux:**
```bash
./mvnw spring-boot:run
```

Once started, the application listens on `http://localhost:3030`.

### Run Tests

**Windows (PowerShell / CMD):**
```powershell
.\mvnw.cmd test
```

**macOS / Linux:**
```bash
./mvnw test
```

---

## API Endpoints

Because `spring-boot-starter-security` is enabled, requests require HTTP Basic authentication (`engineer` / `cse`).

### Application Endpoints

| Method | Endpoint | Description | Example Response |
| :--- | :--- | :--- | :--- |
| `GET` | `/engineers/info` | Returns engineer name and department from properties | `Enginner KareemEldeen works at Computer Science and Engineering (CSE)` |
| `GET` | `/engineers/electronic-engineer` | Calls `getJob()` on the injected `@Qualifier("medicalEngineer")` bean | `Responsible for medical devices implementation` |

### Actuator Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/actuator` | Lists all exposed Actuator endpoints |
| `GET` | `/actuator/health` | Application health status |
| `GET` | `/actuator/info` | Application info metadata |

### Example `curl` Requests

```bash
curl -u engineer:cse http://localhost:3030/engineers/info
curl -u engineer:cse http://localhost:3030/engineers/electronic-engineer
curl -u engineer:cse http://localhost:3030/actuator/health
```
