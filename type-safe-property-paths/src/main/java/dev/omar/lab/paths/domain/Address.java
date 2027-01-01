package dev.omar.lab.paths.domain;

import org.springframework.data.relational.core.mapping.Embedded;

public record Address(String street, String city,
                      @Embedded.Nullable(prefix = "country_") Country country) {
}
