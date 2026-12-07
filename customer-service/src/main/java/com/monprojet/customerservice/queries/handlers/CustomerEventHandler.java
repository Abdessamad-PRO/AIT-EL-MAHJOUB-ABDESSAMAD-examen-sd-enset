package com.monprojet.customerservice.queries.handlers;

import com.monprojet.customerservice.events.*;
import com.monprojet.customerservice.queries.entities.CustomerView;
import com.monprojet.customerservice.queries.repository.CustomerViewRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomerEventHandler {

    private final CustomerViewRepository repository;

    public CustomerEventHandler(CustomerViewRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent evt) {
        repository.save(new CustomerView(
                evt.customerId(), evt.nom(), evt.prenom(), evt.rib(), evt.typePersonne()
        ));
    }

    @EventHandler
    public void on(CustomerUpdatedEvent evt) {
        repository.findById(evt.customerId()).ifPresent(view -> {
            view = new CustomerView(evt.customerId(), evt.nom(), evt.prenom(), evt.rib(), evt.typePersonne());
            repository.save(view);
        });
    }

    @EventHandler
    public void on(CustomerDeletedEvent evt) {
        repository.deleteById(evt.customerId());
    }
}