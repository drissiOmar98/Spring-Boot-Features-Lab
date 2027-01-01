package dev.omar.lab.paths.service;

import java.util.List;

import dev.omar.lab.paths.domain.Address;
import dev.omar.lab.paths.domain.Country;
import dev.omar.lab.paths.domain.Person;
import dev.omar.lab.paths.repository.PersonRepository;
import org.springframework.data.core.TypedPropertyPath;
import org.springframework.data.domain.Sort;
import org.springframework.data.jdbc.core.JdbcAggregateTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Service;

/** The three demos: sorting, criteria queries and nested paths. */
@Service
public class PersonService {

    private final PersonRepository repository;
    private final JdbcAggregateTemplate template;

    PersonService(PersonRepository repository, JdbcAggregateTemplate template) {
        this.repository = repository;
        this.template = template;
    }

    /** Demo 1: sorting. String version: Sort.by("lastName"). */
    public List<Person> findAll(PersonSort sort) {
        return repository.findAll(sort.sort());
    }

    /** Demo 2: criteria query. String version: Criteria.where("lastName"). */
    public List<Person> findByLastName(String lastName) {
        var query = Query.query(Criteria.where(Person::lastName).is(lastName));
        return template.findAll(query, Person.class);
    }

    /** Demo 3: nested path. String version: "address.country.name". */
    public List<Person> findByCountry(String country) {
        var path = TypedPropertyPath.of(Person::address)
                .then(Address::country)
                .then(Country::name);
        var query = Query.query(Criteria.where(path).is(country))
                .sort(Sort.by(Person::lastName));
        return template.findAll(query, Person.class);
    }
}
