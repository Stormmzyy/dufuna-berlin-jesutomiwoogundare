# Dufuna Java Programme: Address

This repository contains my work for the Dufuna Java Programme (Berlin cohort). It is a single Maven project that grows sprint by sprint, with each sprint adding new packages and applications on top of the existing structure.

So far the project contains three runnable console applications:

- **AddressApp**: an introductory program that prints a greeting.
- **MockLekkiPropertyApp**: a property application that manages multiple Lekki properties through a layered architecture (App -> Service -> Repository -> HashMap), supporting save, retrieve, list and update operations.
- **CollectionsPractice**: a practice program that explores core Java classes and collections using `LekkiProperty` objects.

## Sprint Progress

| Sprint | Topic | What was built | Branch |
| --- | --- | --- | --- |
| 1 | Development environment setup | Installed and configured JDK 17, Maven, Git and IntelliJ IDEA. No code. | n/a |
| 2 | Maven project and HelloWorld | Created the `address` Maven project and the `AddressApp` class, which prints `Hello, World!`. | `main` |
| 3 | Lekki Property application | Added the `LekkiProperty` model, the `LekkiPropertyService` interface, the `MockLekkiPropertyService` implementation and the `MockLekkiPropertyApp` entry point. | `feature/jcc_Sprint3` |
| 4 | Java classes and collections | Added `CollectionsPractice`, a program that practises `ArrayList`, `HashSet`, `TreeSet`, `HashMap`, `Queue` (`ArrayDeque`), `String`, `Object`, `Exception` and `System`. | `feature/jcc_Sprint4` |
| 5 | Repository with Java Collections | Added `SimpleLekkiPropertyRepository` interface and `SimpleLekkiPropertyRepositoryImpl` (backed by `HashMap`). Expanded `LekkiPropertyService` with `getProperties` and `updateProperty`, connected `MockLekkiPropertyService` to the repository, and rewrote `MockLekkiPropertyApp` to manage multiple properties. Moved the service classes into `lekki.service` and introduced the `lekki.repository` package. | `feature/jcc_Sprint5` |

## Tech Stack

| Tool | Version |
| --- | --- |
| Java (Amazon Corretto) | 17 |
| Apache Maven | 3.9.x |
| Git | Any recent version |
| IDE (recommended) | IntelliJ IDEA |

The project uses only the Java standard library. There are no external dependencies.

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

Build the project:

```bash
mvn clean install
```

A successful build ends with `BUILD SUCCESS`, compiles the classes into `target/classes` and produces `target/address-1.0-SNAPSHOT.jar`.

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

### From IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA (**File > Open**). It will be detected as a Maven project.
2. Set the project SDK to Java 17 under **File > Project Structure > Project**.
3. Open `AddressApp.java`, `MockLekkiPropertyApp.java` or `CollectionsPractice.java` and click the run icon next to the `main` method.

## Project Structure

```
.
├── pom.xml
├── README.md
├── .gitignore
└── src
    └── main
        └── java
            └── com
                └── dufuna
                    └── berlin
                        └── jesutomiwoogundare
                            ├── address
                            │   └── AddressApp.java
                            ├── lekki
                            │   ├── MockLekkiPropertyApp.java
                            │   ├── repository
                            │   │   ├── SimpleLekkiPropertyRepository.java
                            │   │   └── SimpleLekkiPropertyRepositoryImpl.java
                            │   └── service
                            │       ├── LekkiPropertyService.java
                            │       └── MockLekkiPropertyService.java
                            ├── model
                            │   └── LekkiProperty.java
                            └── practice
                                └── CollectionsPractice.java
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

Build output goes to `target/`, which is not tracked in Git.

## Configuration

Project settings are defined in `pom.xml`:

| Property | Value |
| --- | --- |
| `groupId` | `com.dufuna.berlin.jesutomiwoogundare` |
| `artifactId` | `address` |
| `version` | `1.0-SNAPSHOT` |
| `maven.compiler.source` / `maven.compiler.target` | `17` |
| `project.build.sourceEncoding` | `UTF-8` |

No environment variables or external services are required to run the applications.

## Development Workflow

Each sprint is developed on its own branch and merged into `main` through a pull request.

1. Start from an up-to-date `main` and create the sprint branch:

   ```bash
   git checkout main
   git pull
   git checkout -b feature/jcc_SprintN
   ```

2. Add or change code in `src/main/java`, keeping each class in the package that matches its directory.
3. Build and confirm the build passes:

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

Build output (`target/`) and IDE-specific files (`.idea/`, `*.iml`) are excluded through `.gitignore`.

## Conventions

- Branches are named `feature/jcc_SprintN`, where `N` is the sprint number.
- Class names match their file names (for example, `LekkiProperty` lives in `LekkiProperty.java`).
- Package names mirror the directory structure under `src/main/java`.
- Packages are grouped by role: `model` for data classes, `lekki.service` for service interfaces and their implementations, `lekki.repository` for repository interfaces and their implementations, and one package per application entry point.
- Services are written against an interface (`LekkiPropertyService`) so the mock implementation can later be replaced without changing the calling code.
- `pom.xml` stays at the root of the project.

## Author

**Jesutomiwo Ogundare**
GitHub: [@Stormmzyy](https://github.com/Stormmzyy)
