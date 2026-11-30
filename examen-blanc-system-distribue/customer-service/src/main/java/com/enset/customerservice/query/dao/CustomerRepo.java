package com.enset.customerservice.query.dao;

import com.enset.customerservice.query.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepo extends JpaRepository<Customer, String> {
}
