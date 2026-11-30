package com.enset.customerservice.events;

public record CreateCustomerEvent(String id,String nom, String addresse, String email, String tel) {
}
