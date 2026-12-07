package com.monprojet.transferservice.commands.controllers;

import com.monprojet.transferservice.commands.commands.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers/commands")
public class TransferCommandController {

    private final CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public String createTransfer(@RequestBody CreateTransferRequest request) {
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateTransferCommand(
                id, request.beneficiaryId(), request.sourceRib(),
                request.amount(), request.description(), request.date(), request.type()
        ));
        return id;
    }

    @PutMapping("/{id}/status")
    public void updateStatus(@PathVariable String id, @RequestParam String status) {
        commandGateway.sendAndWait(new UpdateTransferStatusCommand(id, status));
    }

    public record CreateTransferRequest(
            String beneficiaryId,
            String sourceRib,
            BigDecimal amount,
            String description,
            LocalDate date,
            String type
    ) {}
}
