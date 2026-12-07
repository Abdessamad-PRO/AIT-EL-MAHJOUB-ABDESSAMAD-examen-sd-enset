package com.monprojet.transferservice.queries.controller;

import com.monprojet.transferservice.queries.entities.TransferView;
import com.monprojet.transferservice.queries.repository.TransferViewRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers/queries")
public class TransferQueryController {

    private final TransferViewRepository repository;

    public TransferQueryController(TransferViewRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<TransferView> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public TransferView getById(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }
}
