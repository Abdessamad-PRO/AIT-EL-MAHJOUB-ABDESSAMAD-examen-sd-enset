package com.monprojet.customerservice.events;

public record CustomerCreatedEvent(
        String customerId,
        String nom,
        String prenom,
        String rib,
        String typePersonne
) {}