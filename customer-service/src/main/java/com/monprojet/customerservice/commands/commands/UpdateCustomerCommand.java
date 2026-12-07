package com.monprojet.customerservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCustomerCommand {
    @TargetAggregateIdentifier
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
}