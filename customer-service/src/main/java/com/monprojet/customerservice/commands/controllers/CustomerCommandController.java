package com.monprojet.customerservice.commands.controllers;

import com.monprojet.customerservice.commands.commands.CreateCustomerCommand;
import com.monprojet.customerservice.commands.commands.DeleteCustomerCommand;
import com.monprojet.customerservice.commands.commands.UpdateCustomerCommand;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<ResponseEntity<String>> create(@RequestBody CreateCustomerCommand cmd) {
        String id = UUID.randomUUID().toString();
        cmd.setCustomerId(id);
        return commandGateway.send(cmd)
                .thenApply(result -> ResponseEntity.status(HttpStatus.CREATED)
                        .body("Customer créé avec id : " + id));
    }

    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> update(@PathVariable String id,
                                                            @RequestBody UpdateCustomerCommand cmd) {
        cmd.setCustomerId(id);
        return commandGateway.send(cmd)
                .thenApply(result -> ResponseEntity.ok("Customer mis à jour : " + id));
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<String>> delete(@PathVariable String id) {
        DeleteCustomerCommand cmd = DeleteCustomerCommand.builder().customerId(id).build();
        return commandGateway.send(cmd)
                .thenApply(result -> ResponseEntity.ok("Customer supprimé : " + id));
    }
}