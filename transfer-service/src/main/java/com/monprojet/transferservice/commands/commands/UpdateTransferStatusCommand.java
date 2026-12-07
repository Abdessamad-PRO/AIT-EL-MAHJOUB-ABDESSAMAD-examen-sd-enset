package com.monprojet.transferservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateTransferStatusCommand(
        @TargetAggregateIdentifier String transferId,
        String newStatus // EXECUTED, REJECTED, CANCELED
) {}
