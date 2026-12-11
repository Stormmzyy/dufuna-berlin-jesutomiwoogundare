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

### TaxCalculatorApplication (Sprint 6)

A Spring Boot application that calculates Australian resident income tax. The layering is Controller -> Service -> Repository -> H2: `TaxController` calls `TaxCalculatorServiceImpl`, which loads the brackets through `TaxBracketRepository` from an H2 file database.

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

#### Endpoint

`GET /api/tax?income={amount}`

The tax is calculated progressively: each bracket taxes only the part of the income that falls inside it, at that bracket's rate. The bracket amounts are added together and the total is rounded to 2 decimal places.

Example request:

```bash
curl "http://localhost:8080/api/tax?income=50000"
```

Example response (`200 OK`):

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

`rate` is a decimal fraction (`0.3250` means 32.5%), and `upperBound` is `null` for the top bracket.

Invalid input returns `400 Bad Request` with an error message:

| Request | Response body |
| --- | --- |
| `/api/tax?income=-5` | `{"error":"Income must not be negative"}` |
| `/api/tax?income=abc` | `{"error":"Income must be a valid number"}` |
| `/api/tax` | `{"error":"Income is required"}` |

More example totals:

| Income | Total tax |
| --- | --- |
| 18,200 | 0.00 |
| 18,201 | 0.19 |
| 37,000 | 3,572.00 |
| 90,000 | 20,797.00 |
| 180,000 | 54,097.00 |
| 200,000 | 63,097.00 |

Note: the totals follow the bracket rules exactly. The reference Excel video works with rounded cumulative figures, so its totals can differ from this API by about $1 for some incomes.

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
| `TaxControllerTest` | A `@WebMvcTest` that verifies the `200 OK` JSON response (income, totalTax, breakdown) and the three `400 Bad Request` error paths (negative, non-numeric and missing income). |

The Spring Boot test uses an in-memory H2 database (configured in `src/test/resources/application.properties`), so running the tests never touches `./data`.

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
    │   │                       │   └── TaxBracketDataInitializer.java
    │   │                       ├── controller
    │   │                       │   └── TaxController.java
    │   │                       ├── entity
    │   │                       │   └── TaxBracket.java
    │   │                       ├── repository
    │   │                       │   └── TaxBracketRepository.java
    │   │                       └── service
    │   │                           ├── BracketTax.java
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
        │                       │   └── TaxBracketDataInitializerTest.java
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
| `tax.config` | 6 | `TaxBracketDataInitializer`, which seeds the Australian resident tax brackets on startup only when the table is empty. |
| `tax.controller` | 6 | `TaxController`, the REST controller for `GET /api/tax`, which returns `400 Bad Request` for missing, non-numeric or negative income. |
| `tax.entity` | 6 | `TaxBracket`, a JPA entity with `id`, `lowerBound`, `upperBound` (`null` for the top bracket) and `rate`, all amounts as `BigDecimal`. |
| `tax.repository` | 6 | `TaxBracketRepository`, a Spring Data `JpaRepository` with `findAllByOrderByLowerBoundAsc`. |
| `tax.service` | 6 | `TaxCalculatorService`, the service interface, `TaxCalculatorServiceImpl`, which calculates the tax progressively, and the `TaxCalculationResult` and `BracketTax` records returned as JSON. |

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

No environment variables or external services are required to run the applications.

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
