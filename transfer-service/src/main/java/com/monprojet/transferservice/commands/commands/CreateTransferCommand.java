package com.monprojet.transferservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateTransferCommand(
        @TargetAggregateIdentifier String transferId,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDate date,
        String type // NORMAL ou INSTANTANE
) {}
