package com.enset.customerservice.query.handlers;

import com.enset.customerservice.query.dao.CustomerRepo;
import com.enset.customerservice.query.entity.Customer;
import com.enset.customerservice.query.exception.CustomerNotFoundException;
import com.enset.customerservice.query.querys.GetAccountQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerQueryHandler {
    private final CustomerRepo customerRepo;

    @QueryHandler
    public Customer handleGetCustomerById(GetAccountQuery getAccountQuery) {
        return customerRepo.findById(getAccountQuery.id())
                .orElseThrow(() -> new CustomerNotFoundException("customer with id " + getAccountQuery.id() + " not found"));
    }
}
