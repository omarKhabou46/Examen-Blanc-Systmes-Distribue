package com.enset.customerservice.query.controller;

import com.enset.customerservice.query.entity.Customer;
import com.enset.customerservice.query.querys.GetAccountQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customer-service/query")
@RequiredArgsConstructor
public class CustomerReadController {

    private final QueryGateway queryGateway;

    @GetMapping("/{id}")
    public CompletableFuture<Customer> getCustomerById(@PathVariable String id) {
        CompletableFuture<Customer> customer = queryGateway.query(new GetAccountQuery(id), Customer.class);
        return customer;
    }


    @ExceptionHandler(Exception.class)
    public String handleException(Exception e) {
        return e.getMessage();
    }
}
