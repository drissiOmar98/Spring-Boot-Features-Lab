package dev.omar.lab.lazyjdbc.web;

import dev.omar.lab.lazyjdbc.domain.Customer;
import dev.omar.lab.lazyjdbc.service.RegistrationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
class CustomerController {

    record Registration(String name, String email) {
    }

    private final RegistrationService service;

    CustomerController(RegistrationService service) {
        this.service = service;
    }

    @PostMapping
    Customer register(@RequestBody Registration body) {
        return service.register(body.name(), body.email());
    }

    @PostMapping("/query-first")
    Customer registerAfterQuery(@RequestBody Registration body) {
        return service.registerAfterQuery(body.name(), body.email());
    }
}
