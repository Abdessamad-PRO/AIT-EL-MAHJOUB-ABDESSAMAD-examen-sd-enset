package com.monprojet.customerservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateCustomerCommand(
        @TargetAggregateIdentifier String customerId,
        String nom,
        String prenom,
        String rib,
        String typePersonne
) {}