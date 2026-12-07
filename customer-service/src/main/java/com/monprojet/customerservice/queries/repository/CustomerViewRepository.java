package com.monprojet.customerservice.queries.repository;

import com.monprojet.customerservice.queries.entities.CustomerView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerViewRepository extends JpaRepository<CustomerView, String> {}