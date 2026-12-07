package com.monprojet.customerservice.queries.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "customer_view")
@Getter @Setter @Builder @AllArgsConstructor @NoArgsConstructor
public class CustomerView {
    @Id
    private String customerId;
    private String nom;
    private String prenom;
    private String rib;
    private String typePersonne;

}