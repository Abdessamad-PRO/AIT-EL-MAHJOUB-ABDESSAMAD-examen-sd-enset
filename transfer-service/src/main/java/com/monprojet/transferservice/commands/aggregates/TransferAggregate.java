package com.monprojet.transferservice.commands.aggregates;

import com.monprojet.transferservice.commands.commands.*;
import com.monprojet.transferservice.events.*;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.util.Set;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String transferId;
    private String status; // PENDING, EXECUTED, REJECTED, CANCELED

    protected TransferAggregate() {}

    @CommandHandler
    public TransferAggregate(CreateTransferCommand cmd) {
        // Règle 1 : montant > 100 DH
        if (cmd.amount() == null || cmd.amount().compareTo(BigDecimal.valueOf(100)) <= 0) {
            throw new IllegalArgumentException("Le montant doit être strictement supérieur à 100 DH");
        }
        // Règle 2 : solde suffisant (simulé)
        if (!hasSufficientBalance(cmd.sourceRib(), cmd.amount())) {
            throw new IllegalArgumentException("Solde insuffisant sur le compte source");
        }
        apply(new TransferCreatedEvent(
                cmd.transferId(), cmd.beneficiaryId(), cmd.sourceRib(), cmd.amount(),
                cmd.description(), cmd.date(), cmd.type(), "PENDING"
        ));
    }

    @CommandHandler
    public void handle(UpdateTransferStatusCommand cmd) {
        // Transitions autorisées : PENDING -> EXECUTED, PENDING -> REJECTED, PENDING -> CANCELED
        Set<String> allowedFromPending = Set.of("EXECUTED", "REJECTED", "CANCELED");
        if (!"PENDING".equals(this.status) || !allowedFromPending.contains(cmd.newStatus())) {
            throw new IllegalStateException("Transition d'état non autorisée");
        }
        apply(new TransferStatusUpdatedEvent(cmd.transferId(), cmd.newStatus()));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent evt) {
        this.transferId = evt.transferId();
        this.status = evt.status();
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent evt) {
        this.status = evt.newStatus();
    }

    // Simulation de la vérification du solde
    private boolean hasSufficientBalance(String rib, BigDecimal amount) {
        // Pour le POC : on considère que le solde est toujours suffisant
        // Dans un vrai système, on appellerait un service de compte.
        return true;
    }
}
