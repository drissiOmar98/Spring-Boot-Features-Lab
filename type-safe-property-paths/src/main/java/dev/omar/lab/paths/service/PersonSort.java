package dev.omar.lab.paths.service;

import java.util.Arrays;
import java.util.Optional;

import dev.omar.lab.paths.domain.Address;
import dev.omar.lab.paths.domain.Person;
import org.springframework.data.core.TypedPropertyPath;
import org.springframework.data.domain.Sort;

/**
 * Allowlist of the sort fields a client may request.
 * Each value maps to a type-safe path, so renaming a property breaks the build, not production.
 */
public enum PersonSort {

    FIRST_NAME("firstName", Sort.by(Person::firstName)),
    LAST_NAME("lastName", Sort.by(Person::lastName)),
    CITY("city", Sort.by(TypedPropertyPath.of(Person::address).then(Address::city)));

    private final String parameter;
    private final Sort sort;

    PersonSort(String parameter, Sort sort) {
        this.parameter = parameter;
        this.sort = sort;
    }

    public Sort sort() {
        return sort;
    }

    /** Finds the value matching a request parameter, if it is allowed. */
    public static Optional<PersonSort> from(String parameter) {
        return Arrays.stream(values())
                .filter(value -> value.parameter.equals(parameter))
                .findFirst();
    }
}
