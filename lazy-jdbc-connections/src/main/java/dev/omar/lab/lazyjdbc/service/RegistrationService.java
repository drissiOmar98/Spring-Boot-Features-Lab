package dev.omar.lab.lazyjdbc.service;

import dev.omar.lab.lazyjdbc.client.CreditScoreClient;
import dev.omar.lab.lazyjdbc.domain.Customer;
import dev.omar.lab.lazyjdbc.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrationService {

    private final CustomerRepository repository;
    private final CreditScoreClient client;

    RegistrationService(CustomerRepository repository, CreditScoreClient client) {
        this.repository = repository;
        this.client = client;
    }

    /**
     * Lazy pays off: the slow call runs before the first SQL statement,
     * so no pooled connection is held while waiting.
     */
    @Transactional
    public Customer register(String name, String email) {
        int score = client.score(email);
        return repository.save(new Customer(null, name, email, score));
    }

    /**
     * Lazy does not help: count() takes a connection first,
     * and the transaction keeps it during the slow call.
     */
    @Transactional
    public Customer registerAfterQuery(String name, String email) {
        repository.count();
        int score = client.score(email);
        return repository.save(new Customer(null, name, email, score));
    }
}
