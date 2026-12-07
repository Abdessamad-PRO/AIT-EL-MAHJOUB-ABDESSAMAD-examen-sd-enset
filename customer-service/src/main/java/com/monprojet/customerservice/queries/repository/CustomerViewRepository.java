package com.monprojet.customerservice.queries.repository;

import com.monprojet.customerservice.queries.entities.CustomerView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerViewRepository extends JpaRepository<CustomerView, String> {
}