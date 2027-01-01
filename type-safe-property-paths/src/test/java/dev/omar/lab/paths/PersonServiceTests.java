package dev.omar.lab.paths;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import dev.omar.lab.paths.domain.Person;
import dev.omar.lab.paths.repository.PersonRepository;
import dev.omar.lab.paths.service.PersonService;
import dev.omar.lab.paths.service.PersonSort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.data.domain.Sort;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

/** Runs against a real PostgreSQL started by Testcontainers. */
@SpringBootTest
@Testcontainers
class PersonServiceTests {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18");

    @Autowired
    PersonService service;
    @Autowired PersonRepository repository;

    @Test
    void sortsByName() {
        assertThat(service.findAll(PersonSort.LAST_NAME)).extracting(Person::lastName)
                .containsExactly("Ben Salah", "Durand", "Trabelsi");
    }

    @Test
    void filtersByLastName() {
        assertThat(service.findByLastName("Durand")).extracting(Person::firstName).containsExactly("Marie");
    }

    @Test
    void filtersByNestedCountry() {
        assertThat(service.findByCountry("Tunisia")).extracting(Person::firstName).containsExactly("Ali", "Sara");
    }

    @Test
    void stringTypoOnlyFailsAtRuntime() {
        assertThatThrownBy(() -> repository.findAll(Sort.by("lastNme")))
                .isInstanceOf(RuntimeException.class);
    }
}
