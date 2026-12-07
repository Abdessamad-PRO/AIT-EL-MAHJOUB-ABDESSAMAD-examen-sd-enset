package com.monprojet.customerservice.queries.controller; // faute de frappe reprise du tree

import com.monprojet.customerservice.queries.entities.CustomerView;
import com.monprojet.customerservice.queries.repository.CustomerViewRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers/queries")
public class CustomerQueryController {

    private final CustomerViewRepository repository;

    public CustomerQueryController(CustomerViewRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CustomerView> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public CustomerView getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }
}