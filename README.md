# spring-boot-lab

Experiments with new Spring Boot features. Java 25, Spring Boot 4.2.1, Maven. One module per feature.

| Module | Feature |
|---|---|
| `type-safe-property-paths` | Method references instead of string property names (introduced in 4.1) |

## Run (Docker must be running)

```bash
mvn -pl type-safe-property-paths spring-boot:run
curl "http://localhost:8080/people?sort=city"
curl "http://localhost:8080/people/search?country=Tunisia"
mvn -pl type-safe-property-paths test
```

In an IDE, set the working directory to the module folder so that `compose.yaml` is found.

## The idea

`Sort.by("lastNme")` compiles and fails at runtime. `Sort.by(Person::lastNme)` does not compile.
This protects references written in code. Column names sent by users still need validation.

## Add a module

Create a folder with its own `pom.xml` and list it under `<modules>` in the root POM.
