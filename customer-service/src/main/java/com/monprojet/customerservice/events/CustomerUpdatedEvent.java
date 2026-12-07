package com.monprojet.customerservice.events;

public record CustomerUpdatedEvent(
        String customerId,
        String nom,
        String prenom,
        String rib,
        String typePersonne
) {}