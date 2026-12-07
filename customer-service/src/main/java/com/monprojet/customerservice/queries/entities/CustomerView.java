package com.monprojet.customerservice.queries.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customers_view")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerView {
    @Id
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
}