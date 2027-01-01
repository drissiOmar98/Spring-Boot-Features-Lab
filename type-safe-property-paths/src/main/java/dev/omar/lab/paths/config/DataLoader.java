package dev.omar.lab.paths.config;

import java.util.List;

import dev.omar.lab.paths.domain.Address;
import dev.omar.lab.paths.domain.Country;
import dev.omar.lab.paths.domain.Person;
import dev.omar.lab.paths.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
class DataLoader implements CommandLineRunner {

    private final PersonRepository repository;

    DataLoader(PersonRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        var tunisia = new Country("Tunisia", "TN");
        var france = new Country("France", "FR");
        repository.saveAll(List.of(
                person("Sara", "Trabelsi", "Sousse", tunisia),
                person("Ali", "Ben Salah", "Tunis", tunisia),
                person("Marie", "Durand", "Lyon", france)));
    }

    private static Person person(String first, String last, String city, Country country) {
        return new Person(null, first, last, new Address("1 Main Street", city, country));
    }
}
