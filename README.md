# Dufuna Java Programme: Address

This repository contains my work for the Dufuna Java Programme (Berlin cohort). It is a single Maven project that grows sprint by sprint, with each sprint adding new packages and applications on top of the existing structure.

So far the project contains three runnable console applications and one Spring Boot web application:

- **AddressApp**: an introductory program that prints a greeting.
- **MockLekkiPropertyApp**: a property application that manages multiple Lekki properties through a layered architecture (App -> Service -> Repository -> HashMap), supporting save, retrieve, list and update operations.
- **CollectionsPractice**: a practice program that explores core Java classes and collections using `LekkiProperty` objects.
- **TaxCalculatorApplication**: a Spring Boot REST API that calculates Australian resident income tax from tax brackets stored in an H2 database.

## Sprint Progress

| Sprint | Topic | What was built | Branch |
| --- | --- | --- | --- |
| 1 | Development environment setup | Installed and configured JDK 17, Maven, Git and IntelliJ IDEA. No code. | n/a |
| 2 | Maven project and HelloWorld | Created the `address` Maven project and the `AddressApp` class, which prints `Hello, World!`. | `main` |
| 3 | Lekki Property application | Added the `LekkiProperty` model, the `LekkiPropertyService` interface, the `MockLekkiPropertyService` implementation and the `MockLekkiPropertyApp` entry point. | `feature/jcc_Sprint3` |
| 4 | Java classes and collections | Added `CollectionsPractice`, a program that practises `ArrayList`, `HashSet`, `TreeSet`, `HashMap`, `Queue` (`ArrayDeque`), `String`, `Object`, `Exception` and `System`. | `feature/jcc_Sprint4` |
| 5 | Repository with Java Collections | Added `SimpleLekkiPropertyRepository` interface and `SimpleLekkiPropertyRepositoryImpl` (backed by `HashMap`). Expanded `LekkiPropertyService` with `getProperties` and `updateProperty`, connected `MockLekkiPropertyService` to the repository, and rewrote `MockLekkiPropertyApp` to manage multiple properties. Moved the service classes into `lekki.service` and introduced the `lekki.repository` package. | `feature/jcc_Sprint5` |
| 6 | Spring Boot tax calculator and unit testing | Added Spring Boot, Spring Data JPA and H2. Built the `tax` application: a `TaxBracket` entity, a `TaxBracketRepository`, a `TaxCalculatorService` that calculates tax progressively, a `TaxController` exposing `GET /api/tax`, and a config class that seeds the brackets once. Added JUnit 5 and Mockito tests for the tax service, the bracket seeding, `SimpleLekkiPropertyRepositoryImpl` and `MockLekkiPropertyService`. Added a `@WebMvcTest` controller test covering the 200 OK and 400 Bad Request paths. | `feature/jcc_Sprint6` |
| 7 | REST API, validation, Swagger and actuator | Exposed the tax calculator as a versioned REST API under `/api/v1/tax` with POST and GET calculate endpoints, a GET brackets endpoint, request/response DTOs (Java records), Bean Validation, a global exception handler for consistent JSON errors, CORS configuration, springdoc-openapi Swagger UI and Spring Boot Actuator health endpoint. Added `@WebMvcTest` controller tests for all 200 and 400 paths, a unit test for `getBrackets()`, and a `@SpringBootTest` integration test. | `feature/jcc_Sprint7` |

## Tech Stack

| Tool | Version |
| --- | --- |
| Java (Amazon Corretto) | 17 |
| Apache Maven | 3.9.x |
| Spring Boot | 4.2.0 |
| Git | Any recent version |
| IDE (recommended) | IntelliJ IDEA |

Dependencies (managed by `spring-boot-starter-parent`):

| Dependency | Scope | Used for |
| --- | --- | --- |
| `spring-boot-starter-web` | compile | REST controller and embedded Tomcat server |
| `spring-boot-starter-data-jpa` | compile | `TaxBracket` entity and `TaxBracketRepository` |
| `h2` | runtime | File database that stores the tax brackets |
| `spring-boot-starter-test` | test | JUnit 5, Mockito, AssertJ and Spring test support |
| `spring-boot-starter-webmvc-test` | test | `@WebMvcTest` slice tests and MockMvc for controller testing |
| `spring-boot-starter-validation` | compile | Bean Validation (`@NotNull`, `@DecimalMin`) on request DTOs |
| `spring-boot-starter-actuator` | compile | Health endpoint at `/actuator/health` |
| `springdoc-openapi-starter-webmvc-ui` | compile | Swagger UI at `/swagger-ui.html` and OpenAPI spec at `/v3/api-docs` |

The console applications (`AddressApp`, `MockLekkiPropertyApp`, `CollectionsPractice`) still use only the Java standard library.

## Prerequisites

Make sure the following are installed and available on your `PATH`:

- **JDK 17** (Amazon Corretto 17 recommended)
- **Apache Maven 3.9 or later**
- **Git**

Verify your setup:

```bash
java -version
mvn -version
git --version
```

`java -version` should report version 17, and the `Java version` line in the `mvn -version` output should also show 17. If Maven reports a different Java version, check that `JAVA_HOME` points to your JDK 17 installation.

## Getting Started

Clone the repository:

```bash
git clone https://github.com/Stormmzyy/dufuna-berlin-jesutomiwoogundare.git
cd dufuna-berlin-jesutomiwoogundare
```

Build the project and run the tests:

```bash
mvn clean install
```

A successful build ends with `BUILD SUCCESS`, runs all unit tests, compiles the classes into `target/classes` and produces `target/address-1.0-SNAPSHOT.jar`, an executable Spring Boot jar that starts the tax calculator.

## Running the Applications

Build the project first, then run each application from the project root.

### AddressApp (Sprint 2)

```bash
java -cp target/classes com.dufuna.berlin.jesutomiwoogundare.address.AddressApp
```

Expected output:

```
Hello, World!
```

### MockLekkiPropertyApp (Sprint 3, updated in Sprint 5)

The app creates several `LekkiProperty` objects, saves them through the service layer, retrieves them individually and as a list, updates one and exercises edge cases. The layering is App -> Service -> Repository -> HashMap: `MockLekkiPropertyApp` calls `MockLekkiPropertyService`, which delegates to `SimpleLekkiPropertyRepositoryImpl`, which stores properties in a `HashMap<Long, LekkiProperty>`.

```bash
java -cp target/classes com.dufuna.berlin.jesutomiwoogundare.lekki.MockLekkiPropertyApp
```

Sample output (excerpt):

```
=== Saving properties ===
MockLekkiPropertyService.saveProperty called
Saved property 1 (Duplex)
MockLekkiPropertyService.saveProperty called
Saved property 2 (Bungalow)
MockLekkiPropertyService.saveProperty called
Saved property 3 (Apartment)

=== Retrieving property with ID 2 ===
MockLekkiPropertyService.getProperty called
LekkiProperty{propertyId=2, address='5 Fola Osibo Street, Lekki Phase 1, Lagos', type='Bungalow', noOfBedrooms=3, noOfSittingRooms=1, noOfKitchens=1, noOfBathrooms=3, noOfToilets=4, owner='Tunde Bello', description='Bungalow in Lekki', validFrom=2026-01-01, validTo=2027-12-31}

=== Retrieving all properties ===
MockLekkiPropertyService.getProperties called
Total properties: 3
```

The full output also includes sections for updating a property and handling edge cases (looking up a missing ID, attempting to update a non-existent property). Nothing is persisted between runs.

### CollectionsPractice (Sprint 4)

The program creates a few `LekkiProperty` objects and uses them to exercise the core collection types and several commonly used Java classes.

```bash
java -cp target/classes com.dufuna.berlin.jesutomiwoogundare.practice.CollectionsPractice
```

Sample output (excerpt):

```
=== ArrayList ===
1 - Duplex
2 - Bungalow
3 - Apartment
1 - Duplex
Size: 4
Item at index 1: Bungalow

=== HashSet ===
Was the copy of p1 added? false
Size: 3
Unique owners: [Tunde Bello, Ada Obi]

=== TreeSet ===
Sorted property types: [Apartment, Bungalow, Duplex]

=== HashMap ===
Property with ID 2: Bungalow owned by Tunde Bello
Contains ID 5? false
ID 1 -> Duplex
ID 2 -> Bungalow
ID 3 -> Apartment
```

The full output also includes sections for Queue, String, Object, Exception and System.

### TaxCalculatorApplication (Sprint 6, updated in Sprint 7)

A Spring Boot application that calculates Australian resident income tax. The layering is Controller -> Service -> Repository -> H2: `TaxController` calls `TaxCalculatorServiceImpl`, which loads the brackets through `TaxBracketRepository` from an H2 file database. The controller uses request/response DTOs (Java records) and never exposes the JPA entity directly.

Start it with either of these commands from the project root:

```bash
mvn spring-boot:run
```

```bash
java -jar target/address-1.0-SNAPSHOT.jar
```

The server starts on `http://localhost:8080`. Stop it with `Ctrl+C`.

On the first start, `TaxBracketDataInitializer` creates the H2 database in `./data/taxdb` and seeds the brackets below. On later starts the table is no longer empty, so the stored brackets are reused instead of being inserted again. The `data/` folder is excluded from Git; delete it to reset the database.

| Taxable income | Rate |
| --- | --- |
| 0 to 18,200 | 0% |
| 18,200 to 37,000 | 19% |
| 37,000 to 90,000 | 32.5% |
| 90,000 to 180,000 | 37% |
| 180,000 and above | 45% |

#### REST API

All endpoints live under `/api/v1/tax`. The tax is calculated progressively: each bracket taxes only the part of the income that falls inside it, at that bracket's rate. The bracket amounts are added together and the total is rounded to 2 decimal places.

| Method | Path | Description |
| --- | --- | --- |
| POST | `/api/v1/tax/calculate` | Calculate tax from a JSON body |
| GET | `/api/v1/tax/calculate?income={amount}` | Calculate tax from a query parameter |
| GET | `/api/v1/tax/brackets` | List all tax brackets |
| GET | `/actuator/health` | Application health check |
| GET | `/swagger-ui.html` | Swagger UI (interactive API documentation) |

##### POST /api/v1/tax/calculate

```bash
curl -X POST http://localhost:8080/api/v1/tax/calculate \
  -H "Content-Type: application/json" \
  -d '{"income": 50000}'
```

Response (`200 OK`):

```json
{
  "income": 50000.00,
  "totalTax": 7797.00,
  "breakdown": [
    { "lowerBound": 0.00, "upperBound": 18200.00, "rate": 0.0000, "taxableAmount": 18200.00, "tax": 0.00 },
    { "lowerBound": 18200.00, "upperBound": 37000.00, "rate": 0.1900, "taxableAmount": 18800.00, "tax": 3572.00 },
    { "lowerBound": 37000.00, "upperBound": 90000.00, "rate": 0.3250, "taxableAmount": 13000.00, "tax": 4225.00 },
    { "lowerBound": 90000.00, "upperBound": 180000.00, "rate": 0.3700, "taxableAmount": 0.00, "tax": 0.00 },
    { "lowerBound": 180000.00, "upperBound": null, "rate": 0.4500, "taxableAmount": 0.00, "tax": 0.00 }
  ]
}
```

##### GET /api/v1/tax/calculate

```bash
curl "http://localhost:8080/api/v1/tax/calculate?income=200000"
```

Returns the same response format as the POST endpoint.

##### GET /api/v1/tax/brackets

```bash
curl http://localhost:8080/api/v1/tax/brackets
```

Response (`200 OK`):

```json
[
  { "lowerBound": 0.00, "upperBound": 18200.00, "rate": 0.0000 },
  { "lowerBound": 18200.00, "upperBound": 37000.00, "rate": 0.1900 },
  { "lowerBound": 37000.00, "upperBound": 90000.00, "rate": 0.3250 },
  { "lowerBound": 90000.00, "upperBound": 180000.00, "rate": 0.3700 },
  { "lowerBound": 180000.00, "upperBound": null, "rate": 0.4500 }
]
```

`rate` is a decimal fraction (`0.3250` means 32.5%), and `upperBound` is `null` for the top bracket.

##### Error format

All errors return a consistent JSON structure:

```json
{
  "timestamp": "2026-12-12T14:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Income is required",
  "path": "/api/v1/tax/calculate"
}
```

| Request | Message |
| --- | --- |
| POST with `{"income": -5}` | `Income must be zero or more` |
| POST with `{}` | `Income is required` |
| POST with `{bad json}` | `Malformed JSON request body` |
| GET with `?income=abc` | `Income must be a valid number` |
| GET without `income` | `Income is required` |

For query parameters, the message is built from the parameter name. Unknown paths (`404`) and unsupported methods (`405`) use the same format, and so do server errors (`500`), which are logged and return a generic message so internal details are never exposed:

| Server error | Message |
| --- | --- |
| No tax brackets stored, or another invalid server state | `The service is not ready to handle this request` |
| Any other unexpected error | `An unexpected error occurred` |

##### CORS

Browser applications can call `/api/**` with GET and POST only from the origins listed in `app.cors.allowed-origins`. The default in `application.properties` is `http://localhost:3000`, and requests from any other origin get `403 Forbidden`. Tools that send no `Origin` header, such as `curl`, are not affected.

To allow other origins, use a comma-separated list. Include the scheme and port, with no trailing slash. The list replaces the default, so add `http://localhost:3000` again if you still need it.

Either edit `src/main/resources/application.properties`:

```properties
app.cors.allowed-origins=https://app.example.com,https://admin.example.com
```

Or set the `APP_CORS_ALLOWED_ORIGINS` environment variable, which overrides the file without a code change:

```bash
APP_CORS_ALLOWED_ORIGINS="https://app.example.com,https://admin.example.com" java -jar target/address-1.0-SNAPSHOT.jar
```

In PowerShell:

```powershell
$env:APP_CORS_ALLOWED_ORIGINS = "https://app.example.com,https://admin.example.com"
java -jar target/address-1.0-SNAPSHOT.jar
```

##### Swagger UI and health

- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) -- interactive documentation where you can try each endpoint in the browser.
- **Health**: [http://localhost:8080/actuator/health](http://localhost:8080/actuator/health) -- returns `{"status":"UP"}` when the application is running.

##### More example totals

| Income | Total tax |
| --- | --- |
| 18,200 | 0.00 |
| 18,201 | 0.19 |
| 37,000 | 3,572.00 |
| 90,000 | 20,797.00 |
| 180,000 | 54,097.00 |
| 200,000 | 63,097.00 |

Note: the totals follow the bracket rules exactly. The reference Excel video works with rounded cumulative figures, so its totals can differ from this API by about $1 for some incomes.

#### Microservices

The tax calculator is a self-contained Spring Boot application with its own database, REST API and health endpoint. It could run as an independent microservice that other applications call over HTTP: a payroll system, a financial planning tool or a web frontend could each POST an income to `/api/v1/tax/calculate` and receive the tax breakdown without knowing how the calculation works or where the brackets are stored. The versioned API path (`/api/v1/`) allows the service to evolve its contract without breaking existing clients, the configurable CORS origins let trusted browser-based applications call it directly, and the Swagger UI makes it easy for new consumers to discover and test the endpoints.

### From IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA (**File > Open**). It will be detected as a Maven project.
2. Set the project SDK to Java 17 under **File > Project Structure > Project**.
3. Open `AddressApp.java`, `MockLekkiPropertyApp.java`, `CollectionsPractice.java` or `TaxCalculatorApplication.java` and click the run icon next to the `main` method.

## Running the Tests

The tests use JUnit 5, Mockito, AssertJ and MockMvc, and live in `src/test/java` under the same packages as the classes they test.

Run all tests:

```bash
mvn test
```

Run a single test class:

```bash
mvn test -Dtest=TaxCalculatorServiceImplTest
```

| Test class | What it covers |
| --- | --- |
| `TaxCalculatorServiceImplTest` | Progressive tax calculation with a Mockito mock of `TaxBracketRepository`: incomes of 0, 18,200, 18,201, 37,000, 90,000, 180,000 and 200,000, the per-bracket breakdown, negative and null income, missing brackets and a null repository. |
| `TaxBracketDataInitializerTest` | A `@SpringBootTest` that checks the 5 brackets are seeded on startup and that running the seeder again does not duplicate them. |
| `SimpleLekkiPropertyRepositoryImplTest` | `save`, `findById` (existing and missing ID), `findAll` (empty and non-empty), `update` (existing and missing ID) and null properties. |
| `MockLekkiPropertyServiceTest` | Each service method against a real `SimpleLekkiPropertyRepositoryImpl`, plus the null repository check in the constructor. |
| `TaxControllerTest` | A `@WebMvcTest` covering POST calculate 200, GET calculate 200, GET brackets 200, and all 400 error paths (negative, missing, non-numeric and malformed JSON for both POST and GET), plus the 404, 405 and 500 error responses. |
| `CorsConfigTest` | A `@WebMvcTest` that checks the default origin is allowed, other origins are rejected and a comma-separated list is supported. |
| `TaxApiIntegrationTest` | A `@SpringBootTest` integration test that calls POST and GET `/api/v1/tax/calculate` (income 50,000 gives totalTax 7,797.00), GET `/api/v1/tax/brackets` and GET `/actuator/health` end to end. |

The Spring Boot tests use an in-memory H2 database (configured in `src/test/resources/application.properties`), so running the tests never touches `./data`.

## Project Structure

```
.
├── pom.xml
├── README.md
├── .gitignore
└── src
    ├── main
    │   ├── java
    │   │   └── com
    │   │       └── dufuna
    │   │           └── berlin
    │   │               └── jesutomiwoogundare
    │   │                   ├── address
    │   │                   │   └── AddressApp.java
    │   │                   ├── lekki
    │   │                   │   ├── MockLekkiPropertyApp.java
    │   │                   │   ├── repository
    │   │                   │   │   ├── SimpleLekkiPropertyRepository.java
    │   │                   │   │   └── SimpleLekkiPropertyRepositoryImpl.java
    │   │                   │   └── service
    │   │                   │       ├── LekkiPropertyService.java
    │   │                   │       └── MockLekkiPropertyService.java
    │   │                   ├── model
    │   │                   │   └── LekkiProperty.java
    │   │                   ├── practice
    │   │                   │   └── CollectionsPractice.java
    │   │                   └── tax
    │   │                       ├── TaxCalculatorApplication.java
    │   │                       ├── config
    │   │                       │   ├── CorsConfig.java
    │   │                       │   ├── OpenApiConfig.java
    │   │                       │   └── TaxBracketDataInitializer.java
    │   │                       ├── controller
    │   │                       │   └── TaxController.java
    │   │                       ├── dto
    │   │                       │   ├── ApiErrorResponse.java
    │   │                       │   ├── BracketTaxResponse.java
    │   │                       │   ├── TaxBracketResponse.java
    │   │                       │   ├── TaxCalculationRequest.java
    │   │                       │   └── TaxCalculationResponse.java
    │   │                       ├── entity
    │   │                       │   └── TaxBracket.java
    │   │                       ├── exception
    │   │                       │   └── GlobalExceptionHandler.java
    │   │                       ├── repository
    │   │                       │   └── TaxBracketRepository.java
    │   │                       └── service
    │   │                           ├── BracketTax.java
    │   │                           ├── TaxBracketDetails.java
    │   │                           ├── TaxCalculationResult.java
    │   │                           ├── TaxCalculatorService.java
    │   │                           └── TaxCalculatorServiceImpl.java
    │   └── resources
    │       └── application.properties
    └── test
        ├── java
        │   └── com
        │       └── dufuna
        │           └── berlin
        │               └── jesutomiwoogundare
        │                   ├── lekki
        │                   │   ├── repository
        │                   │   │   └── SimpleLekkiPropertyRepositoryImplTest.java
        │                   │   └── service
        │                   │       └── MockLekkiPropertyServiceTest.java
        │                   └── tax
        │                       ├── config
        │                       │   ├── CorsConfigTest.java
        │                       │   └── TaxBracketDataInitializerTest.java
        │                       ├── controller
        │                       │   ├── TaxApiIntegrationTest.java
        │                       │   └── TaxControllerTest.java
        │                       └── service
        │                           └── TaxCalculatorServiceImplTest.java
        └── resources
            └── application.properties
```

All packages sit under the base package `com.dufuna.berlin.jesutomiwoogundare`.

| Package | Sprint | Contents |
| --- | --- | --- |
| `address` | 2 | `AddressApp`, the HelloWorld entry point. |
| `lekki` | 3 | `MockLekkiPropertyApp`, the entry point that creates multiple properties and exercises save, retrieve, list and update operations through the service and repository layers. |
| `lekki.repository` | 5 | `SimpleLekkiPropertyRepository`, an interface declaring `save`, `findById`, `findAll` and `update`, and `SimpleLekkiPropertyRepositoryImpl`, a `HashMap`-backed implementation. |
| `lekki.service` | 3, 5 | `LekkiPropertyService`, an interface with `saveProperty`, `getProperty`, `getProperties` and `updateProperty`, and `MockLekkiPropertyService`, which delegates each call to a `SimpleLekkiPropertyRepository` and logs to the console. Moved from `service` to `lekki.service` in Sprint 5. |
| `model` | 3 | `LekkiProperty`, a plain Java class describing a property: ID, address, type, room counts (bedrooms, sitting rooms, kitchens, bathrooms, toilets), owner, description and a validity period (`validFrom` and `validTo` as `LocalDate`). It provides getters and setters and overrides `toString`, `equals` and `hashCode`. |
| `practice` | 4 | `CollectionsPractice`, a program that creates sample `LekkiProperty` objects and uses them to practise `ArrayList`, `HashSet`, `TreeSet`, `HashMap`, `Queue` (`ArrayDeque`), `String`, `Object`, `Exception` and `System`. |
| `tax` | 6 | `TaxCalculatorApplication`, the `@SpringBootApplication` entry point for the tax calculator. |
| `tax.config` | 6, 7 | `TaxBracketDataInitializer`, which seeds the Australian resident tax brackets on startup only when the table is empty. `CorsConfig`, which allows GET and POST on `/api/**` from the origins in `app.cors.allowed-origins`. `OpenApiConfig`, which sets the Swagger UI title and description. |
| `tax.controller` | 6, 7 | `TaxController`, the REST controller for `POST /api/v1/tax/calculate`, `GET /api/v1/tax/calculate` and `GET /api/v1/tax/brackets`. Uses request/response DTOs and delegates to `TaxCalculatorService`. |
| `tax.dto` | 7 | `TaxCalculationRequest`, `TaxCalculationResponse`, `BracketTaxResponse`, `TaxBracketResponse` and `ApiErrorResponse`, all Java records used for JSON serialization. |
| `tax.entity` | 6 | `TaxBracket`, a JPA entity with `id`, `lowerBound`, `upperBound` (`null` for the top bracket) and `rate`, all amounts as `BigDecimal`. |
| `tax.exception` | 7 | `GlobalExceptionHandler`, a `@RestControllerAdvice` that returns consistent `ApiErrorResponse` JSON for validation errors, type mismatches, missing parameters, malformed JSON, business rule violations and unexpected server errors. |
| `tax.repository` | 6 | `TaxBracketRepository`, a Spring Data `JpaRepository` with `findAllByOrderByLowerBoundAsc`. |
| `tax.service` | 6, 7 | `TaxCalculatorService`, the service interface with `calculateTax` and `getBrackets`. `TaxCalculatorServiceImpl`, which calculates the tax progressively and returns the stored brackets. `TaxCalculationResult`, `BracketTax` and `TaxBracketDetails` records for the domain model, which `TaxController` maps to DTOs. |

Build output goes to `target/` and the H2 database goes to `data/`. Neither is tracked in Git.

## Configuration

Project settings are defined in `pom.xml`:

| Property | Value |
| --- | --- |
| `parent` | `org.springframework.boot:spring-boot-starter-parent:4.2.0` |
| `groupId` | `com.dufuna.berlin.jesutomiwoogundare` |
| `artifactId` | `address` |
| `version` | `1.0-SNAPSHOT` |
| `java.version` | `17` |
| `project.build.sourceEncoding` | `UTF-8` |
| `spring-boot-maven-plugin` `mainClass` | `com.dufuna.berlin.jesutomiwoogundare.tax.TaxCalculatorApplication` |

The `mainClass` is set explicitly because the project contains several classes with a `main` method.

Tax calculator settings are defined in `src/main/resources/application.properties`:

| Property | Value |
| --- | --- |
| `server.port` | `8080` |
| `spring.datasource.url` | `jdbc:h2:file:./data/taxdb` |
| `spring.jpa.hibernate.ddl-auto` | `update` |
| `app.cors.allowed-origins` | `http://localhost:3000` (comma-separated list, see [CORS](#cors)) |

No environment variables or external services are required to run the applications. `APP_CORS_ALLOWED_ORIGINS` is optional and overrides `app.cors.allowed-origins`.

## Development Workflow

Each sprint is developed on its own branch and merged into `main` through a pull request.

1. Start from an up-to-date `main` and create the sprint branch:

   ```bash
   git checkout main
   git pull
   git checkout -b feature/jcc_SprintN
   ```

2. Add or change code in `src/main/java`, keeping each class in the package that matches its directory. Add tests for it in `src/test/java` under the same package.
3. Build and confirm the build and all tests pass:

   ```bash
   mvn clean install
   ```

4. Run the new application and check its output.
5. Update this README:
   - add a row to the **Sprint Progress** table
   - add the run command and expected output under **Running the Applications**
   - add any new packages to the **Project Structure** tree and package table
6. Commit and push the branch:

   ```bash
   git add .
   git commit -m "Sprint N: short description of the change"
   git push -u origin feature/jcc_SprintN
   ```

7. Open a pull request from `feature/jcc_SprintN` into `main` on GitHub, share it with the mentors for review and merge only after their approval. Never push directly to `main`.

Build output (`target/`), the H2 database (`data/`) and IDE-specific files (`.idea/`, `*.iml`) are excluded through `.gitignore`.

## Conventions

- Branches are named `feature/jcc_SprintN`, where `N` is the sprint number.
- Class names match their file names (for example, `LekkiProperty` lives in `LekkiProperty.java`).
- Package names mirror the directory structure under `src/main/java`.
- Packages are grouped by role: `model` for data classes, `lekki.service` for service interfaces and their implementations, `lekki.repository` for repository interfaces and their implementations, and one package per application entry point. The `tax` application follows the same idea with `entity`, `repository`, `service`, `controller` and `config` sub-packages.
- Services are written against an interface (`LekkiPropertyService`, `TaxCalculatorService`) so the implementation can be replaced without changing the calling code.
- Money and tax rates use `BigDecimal`, never `double`.
- Test classes are named after the class they test with a `Test` suffix, and each test has a `@DisplayName`.
- `pom.xml` stays at the root of the project.

## Author

**Jesutomiwo Ogundare**
GitHub: [@Stormmzyy](https://github.com/Stormmzyy)
