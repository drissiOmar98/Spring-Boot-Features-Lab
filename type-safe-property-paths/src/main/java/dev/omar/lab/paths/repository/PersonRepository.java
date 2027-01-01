package dev.omar.lab.paths.repository;

import dev.omar.lab.paths.domain.Person;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;

public interface PersonRepository
        extends ListCrudRepository<Person, Long>, ListPagingAndSortingRepository<Person, Long> {
}
