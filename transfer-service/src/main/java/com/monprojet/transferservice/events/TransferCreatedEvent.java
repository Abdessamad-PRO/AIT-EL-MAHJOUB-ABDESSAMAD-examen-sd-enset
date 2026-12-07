package com.monprojet.transferservice.events;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransferCreatedEvent(
        String transferId,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDate date,
        String type,
        String status
) {}
