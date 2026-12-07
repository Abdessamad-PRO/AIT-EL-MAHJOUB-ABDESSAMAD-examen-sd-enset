package com.monprojet.customerservice.commands.controllers;

import com.monprojet.customerservice.commands.commands.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers/commands")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    public CustomerCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public String createCustomer(@RequestBody CreateCustomerRequest request) {
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateCustomerCommand(
                id, request.nom(), request.prenom(), request.rib(), request.typePersonne()
        ));
        return id;
    }

    @PutMapping("/{id}")
    public void updateCustomer(@PathVariable String id, @RequestBody UpdateCustomerRequest request) {
        commandGateway.sendAndWait(new UpdateCustomerCommand(
                id, request.nom(), request.prenom(), request.rib(), request.typePersonne()
        ));
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable String id) {
        commandGateway.sendAndWait(new DeleteCustomerCommand(id));
    }

    public record CreateCustomerRequest(String nom, String prenom, String rib, String typePersonne) {}
    public record UpdateCustomerRequest(String nom, String prenom, String rib, String typePersonne) {}
}