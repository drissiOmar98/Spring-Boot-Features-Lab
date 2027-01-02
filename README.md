# Spring Boot Features Lab

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-4169E1)

Hands-on experiments with new Spring Boot features. Each feature lives in its own Maven module.

## Modules

| Module | What it shows | Introduced in |
|---|---|---|
| [type-safe-property-paths](type-safe-property-paths) | Method references instead of string property names in Spring Data | Spring Boot 4.1 |
| [lazy-jdbc-connections](lazy-jdbc-connections) | A pooled connection is taken only when SQL runs | Spring Boot 4.1 |

## Prerequisites

- JDK 25
- Docker Desktop, running

## Quick start (PowerShell)

```powershell
.\mvnw.cmd test
.\mvnw.cmd -pl type-safe-property-paths spring-boot:run
```

In another terminal:

```powershell
curl.exe "http://localhost:8080/people?sort=city"
curl.exe "http://localhost:8080/people/search?country=Tunisia"
```

In an IDE, set the working directory to the module folder so that `compose.yaml` is found.

## Module structure

```
type-safe-property-paths/
├── requests.http          Manual API tests
├── compose.yaml           PostgreSQL
└── src/main/java/dev/omar/lab/paths/
    ├── Application.java
    ├── config/            Sample data
    ├── domain/            Person, Address, Country
    ├── repository/        PersonRepository
    ├── service/           PersonService, PersonSort
    └── web/               PersonController
```

## API

| Request | Result |
|---|---|
| `GET /people?sort=firstName\|lastName\|city` | All people, sorted (default `lastName`) |
| `GET /people/by-last-name?lastName=Durand` | Filter by last name |
| `GET /people/search?country=Tunisia` | Filter by nested country name |

Open [requests.http](type-safe-property-paths/requests.http) to run them from your IDE.

## Type-safe property paths

| Use case | String-based | Type-safe |
|---|---|---|
| Sorting | `Sort.by("lastName")` | `Sort.by(Person::lastName)` |
| Criteria | `Criteria.where("lastName")` | `Criteria.where(Person::lastName)` |
| Nested path | `"address.country.name"` | `TypedPropertyPath.of(Person::address).then(Address::country).then(Country::name)` |

A typo in a string only fails at runtime. A typo in a method reference fails at compile time.

Sort fields sent by users are still strings, so the `PersonSort` enum maps an allowlist of values to typed paths. `PersonController` rejects anything else with a 400.

## Lazy JDBC connections

```properties
spring.datasource.connection-fetch=lazy
```

Inside `@Transactional`, eager mode (the default) takes a connection when the transaction starts. Lazy mode waits for the first SQL statement.

It helps when slow work runs before that statement. It does not help when a query runs first.

```powershell
# lazy (configured in application.properties)
.\mvnw.cmd -pl lazy-jdbc-connections spring-boot:run
# eager, for comparison
.\mvnw.cmd -pl lazy-jdbc-connections spring-boot:run "-Dspring-boot.run.arguments=--spring.datasource.connection-fetch=eager"
```

Run [requests.http](lazy-jdbc-connections/requests.http) and compare `hikaricp.connections.usage`. Inspired by Dan Vega's Lazy JDBC Connections video.

## Adding a module

1. Create a folder with its own `pom.xml` that uses the root POM as parent.
2. Add it under `<modules>` in the root `pom.xml`.
3. Add a row to the table above.


