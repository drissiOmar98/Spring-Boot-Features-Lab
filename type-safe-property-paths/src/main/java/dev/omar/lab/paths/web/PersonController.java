package dev.omar.lab.paths.web;

import java.util.List;

import dev.omar.lab.paths.domain.Person;
import dev.omar.lab.paths.service.PersonService;
import dev.omar.lab.paths.service.PersonSort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** REST endpoints for trying the demos. See requests.http. */
@RestController
@RequestMapping("/people")
class PersonController {

    private final PersonService service;

    PersonController(PersonService service) {
        this.service = service;
    }

    /** Lists everyone. An unknown sort field gives a 400. */
    @GetMapping
    List<Person> all(@RequestParam(defaultValue = "lastName") String sort) {
        var personSort = PersonSort.from(sort).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown sort: " + sort));
        return service.findAll(personSort);
    }

    @GetMapping("/by-last-name")
    List<Person> byLastName(@RequestParam String lastName) {
        return service.findByLastName(lastName);
    }

    @GetMapping("/search")
    List<Person> byCountry(@RequestParam String country) {
        return service.findByCountry(country);
    }
}
