package com.gustavodscruz.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@Entity
@NoArgsConstructor
public class Account extends PanacheEntity {
    @NotEmpty(message = "Name is mandatory.")
    private String name;
    private BigDecimal balance;
}
