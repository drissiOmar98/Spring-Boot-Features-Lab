package dev.omar.lab.lazyjdbc.repository;

import dev.omar.lab.lazyjdbc.domain.Customer;
import org.springframework.data.repository.ListCrudRepository;

public interface CustomerRepository extends ListCrudRepository<Customer, Long> {
}
