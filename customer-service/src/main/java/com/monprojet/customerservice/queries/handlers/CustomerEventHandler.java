package com.monprojet.customerservice.queries.handlers;

import com.monprojet.customerservice.events.CustomerCreatedEvent;
import com.monprojet.customerservice.events.CustomerDeletedEvent;
import com.monprojet.customerservice.events.CustomerUpdatedEvent;
import com.monprojet.customerservice.queries.entities.CustomerView;
import com.monprojet.customerservice.queries.repository.CustomerViewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerEventHandler {

    private final CustomerViewRepository repository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        log.info(">>> CustomerCreatedEvent reçu pour id={}", event.getCustomerId());
        repository.save(CustomerView.builder()
                .customerId(event.getCustomerId())
                .firstName(event.getFirstName())
                .lastName(event.getLastName())
                .email(event.getEmail())
                .phone(event.getPhone())
                .build());
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {
        log.info(">>> CustomerUpdatedEvent reçu pour id={}", event.getCustomerId());
        repository.findById(event.getCustomerId()).ifPresent(view -> {
            view.setFirstName(event.getFirstName());
            view.setLastName(event.getLastName());
            view.setEmail(event.getEmail());
            view.setPhone(event.getPhone());
            repository.save(view);
        });
    }

    @EventHandler
    public void on(CustomerDeletedEvent event) {
        log.info(">>> CustomerDeletedEvent reçu pour id={}", event.getCustomerId());
        repository.deleteById(event.getCustomerId());
    }
}