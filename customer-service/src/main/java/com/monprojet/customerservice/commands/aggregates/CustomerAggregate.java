package com.monprojet.customerservice.commands.aggregates;

import com.monprojet.customerservice.commands.commands.*;
import com.monprojet.customerservice.events.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class CustomerAggregate {

    @AggregateIdentifier
    private String customerId;
    private String nom;
    private String prenom;
    private String rib;
    private String typePersonne;

    protected CustomerAggregate() {}

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand cmd) {
        // Règle métier : validation du RIB (simulée)
        if (!isValidRib(cmd.rib())) {
            throw new IllegalArgumentException("RIB invalide");
        }
        if (cmd.typePersonne() == null ||
                (!cmd.typePersonne().equals("PHYSIQUE") && !cmd.typePersonne().equals("MORALE"))) {
            throw new IllegalArgumentException("Type de personne invalide");
        }
        apply(new CustomerCreatedEvent(
                cmd.customerId(), cmd.nom(), cmd.prenom(), cmd.rib(), cmd.typePersonne()
        ));
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand cmd) {
        if (!isValidRib(cmd.rib())) {
            throw new IllegalArgumentException("RIB invalide");
        }
        apply(new CustomerUpdatedEvent(
                cmd.customerId(), cmd.nom(), cmd.prenom(), cmd.rib(), cmd.typePersonne()
        ));
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand cmd) {
        apply(new CustomerDeletedEvent(cmd.customerId()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent evt) {
        this.customerId = evt.customerId();
        this.nom = evt.nom();
        this.prenom = evt.prenom();
        this.rib = evt.rib();
        this.typePersonne = evt.typePersonne();
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent evt) {
        this.nom = evt.getnom();
        this.prenom = evt.prenom();
        this.rib = evt.rib();
        this.typePersonne = evt.typePersonne();
    }

    // Méthode privée simulant l'appel au service REST de validation du RIB
    private boolean isValidRib(String rib) {
        // Pour le POC : un RIB est valide s'il contient exactement 24 caractères alphanumériques
        return rib != null && rib.matches("[A-Za-z0-9]{24}");
    }
}