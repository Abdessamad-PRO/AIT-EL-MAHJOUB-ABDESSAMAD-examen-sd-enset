package com.monprojet.customerservice.commands.aggregates;

import com.monprojet.customerservice.commands.commands.CreateCustomerCommand;
import com.monprojet.customerservice.commands.commands.DeleteCustomerCommand;
import com.monprojet.customerservice.commands.commands.UpdateCustomerCommand;
import com.monprojet.customerservice.events.CustomerCreatedEvent;
import com.monprojet.customerservice.events.CustomerDeletedEvent;
import com.monprojet.customerservice.events.CustomerUpdatedEvent;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class CustomerAggregate {

    @AggregateIdentifier
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    // ==================== COMMAND HANDLERS ====================

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand cmd) {
        // Validations métier
        if (cmd.getEmail() == null || cmd.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email obligatoire");
        }
        AggregateLifecycle.apply(CustomerCreatedEvent.builder()
                .customerId(cmd.getCustomerId())
                .firstName(cmd.getFirstName())
                .lastName(cmd.getLastName())
                .email(cmd.getEmail())
                .phone(cmd.getPhone())
                .build());
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand cmd) {
        if (this.customerId == null) {
            throw new IllegalStateException("Customer inexistant");
        }
        AggregateLifecycle.apply(CustomerUpdatedEvent.builder()
                .customerId(cmd.getCustomerId())
                .firstName(cmd.getFirstName())
                .lastName(cmd.getLastName())
                .email(cmd.getEmail())
                .phone(cmd.getPhone())
                .build());
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand cmd) {
        AggregateLifecycle.apply(CustomerDeletedEvent.builder()
                .customerId(cmd.getCustomerId())
                .build());
    }

    // ==================== EVENT SOURCING HANDLERS ====================
    // Rejoue les événements pour reconstruire l'état de l'agrégat

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.customerId = event.getCustomerId();
        this.firstName  = event.getFirstName();
        this.lastName   = event.getLastName();
        this.email      = event.getEmail();
        this.phone      = event.getPhone();
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {
        this.firstName = event.getFirstName();
        this.lastName  = event.getLastName();
        this.email     = event.getEmail();
        this.phone     = event.getPhone();
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {
        AggregateLifecycle.markDeleted();
    }
}