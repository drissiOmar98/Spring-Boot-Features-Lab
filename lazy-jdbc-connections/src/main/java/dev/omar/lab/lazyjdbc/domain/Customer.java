package dev.omar.lab.lazyjdbc.domain;

import org.springframework.data.annotation.Id;

/** Stored in the customer table. */
public record Customer(@Id Long id, String name, String email, int creditScore) {
}
