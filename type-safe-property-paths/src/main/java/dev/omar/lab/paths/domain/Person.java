package dev.omar.lab.paths.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Embedded;

public record Person(
        @Id Long id,
        String firstName,
        String lastName,
        @Embedded.Nullable(prefix = "address_") Address address) {
}
