package com.enset.customerservice.command.controller;

import com.enset.customerservice.command.commands.CreateCustomerCommand;
import com.enset.customerservice.command.dtos.AccountRequestDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/customer-service")
@RequiredArgsConstructor
public class CustomerController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createCustomer(@RequestBody AccountRequestDTO accountRequestDTO) {
        CompletableFuture<String> customer = commandGateway.send(new CreateCustomerCommand(
                UUID.randomUUID().toString(),
                accountRequestDTO.nom(),
                accountRequestDTO.addresse(),
                accountRequestDTO.email(),
                accountRequestDTO.tel()
        ));
        return customer;
    }


    @GetMapping("/events/{accountId}")
    public Stream<?> eventsStream(@PathVariable String accountId) {
        return eventStore.readEvents(accountId).asStream();
    }

}
