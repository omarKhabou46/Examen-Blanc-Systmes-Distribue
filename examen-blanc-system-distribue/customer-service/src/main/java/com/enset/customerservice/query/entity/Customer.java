package com.enset.customerservice.query.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Customer {
    @Id
    private String id;
    private String nom;
    private String addresse;
    private String email;
    private String tel;
}
