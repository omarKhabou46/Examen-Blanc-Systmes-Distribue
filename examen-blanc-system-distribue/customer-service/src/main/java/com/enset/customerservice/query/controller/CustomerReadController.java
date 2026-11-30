package com.enset.customerservice.query.controller;

import com.enset.customerservice.query.entity.Customer;
import com.enset.customerservice.query.querys.GetCustomerQuery;
import com.enset.customerservice.query.querys.GetAllCustomersQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customer-service/query")
@RequiredArgsConstructor
public class CustomerReadController {

    private final QueryGateway queryGateway;

    @GetMapping("/{id}")
    public CompletableFuture<Customer> getCustomerById(@PathVariable String id) {
        CompletableFuture<Customer> customer = queryGateway.query(new GetCustomerQuery(id), Customer.class);
        return customer;
    }

    @GetMapping
    public CompletableFuture<List<Customer>> getAllCustomers() {
        CompletableFuture<List<Customer>> customers = queryGateway.query(new GetAllCustomersQuery(), ResponseTypes.multipleInstancesOf(Customer.class));
        return customers;
    }


    @ExceptionHandler(Exception.class)
    public String handleException(Exception e) {
        return e.getMessage();
    }
}
