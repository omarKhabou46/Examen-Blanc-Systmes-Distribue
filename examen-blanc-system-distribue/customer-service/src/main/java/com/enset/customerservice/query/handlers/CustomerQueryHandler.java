package com.enset.customerservice.query.handlers;

import com.enset.customerservice.query.dao.CustomerRepo;
import com.enset.customerservice.query.entity.Customer;
import com.enset.customerservice.query.exception.CustomerNotFoundException;
import com.enset.customerservice.query.querys.GetCustomerQuery;
import com.enset.customerservice.query.querys.GetAllCustomersQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomerQueryHandler {
    private final CustomerRepo customerRepo;

    @QueryHandler
    public Customer handleGetCustomerById(GetCustomerQuery getCustomerQuery) {
        return customerRepo.findById(getCustomerQuery.id())
                .orElseThrow(() -> new CustomerNotFoundException("customer with id " + getCustomerQuery.id() + " not found"));
    }

    @QueryHandler
    public List<Customer> handleGetCustomers(GetAllCustomersQuery getAllCustomersQuery) {
        return customerRepo.findAll();
    }
}
