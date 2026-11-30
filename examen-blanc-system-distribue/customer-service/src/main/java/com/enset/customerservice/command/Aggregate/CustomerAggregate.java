package com.enset.customerservice.command.Aggregate;

import com.enset.customerservice.command.commands.CreateCustomerCommand;
import com.enset.customerservice.events.CreateCustomerEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor @NoArgsConstructor
public class CustomerAggregate {

    @AggregateIdentifier
    private String customerId;

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand createCustomerCommand) {
        AggregateLifecycle.apply(
                new CreateCustomerEvent(
                        createCustomerCommand.getId(),
                        createCustomerCommand.getNom(),
                        createCustomerCommand.getAddresse(),
                        createCustomerCommand.getEmail(),
                        createCustomerCommand.getTel()
                        )
        );
    }

    @EventSourcingHandler
    public void handleCreateCustomer(CreateCustomerEvent createCustomerEvent) {
        this.customerId = createCustomerEvent.id();
    }

}
