package com.enset.customerservice.query.handlers;

import com.enset.customerservice.events.CreateCustomerEvent;
import com.enset.customerservice.query.dao.CustomerRepo;
import com.enset.customerservice.query.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerEventHandler {
    private final CustomerRepo customerRepo;

    @EventHandler
    public void handleCreateCustomerEvent(CreateCustomerEvent createCustomerEvent) {
        Customer customer = Customer.builder()
                .id(createCustomerEvent.id())
                .nom(createCustomerEvent.nom())
                .addresse(createCustomerEvent.addresse())
                .email(createCustomerEvent.email())
                .tel(createCustomerEvent.tel())
                .build();
        customerRepo.save(customer);
    }
}
