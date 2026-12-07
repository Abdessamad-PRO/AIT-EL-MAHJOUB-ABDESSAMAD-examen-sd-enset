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
public class DeleteCustomerCommand {
    @TargetAggregateIdentifier
    private String customerId;
}