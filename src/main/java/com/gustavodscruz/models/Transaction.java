package com.gustavodscruz.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Transaction extends PanacheEntity {

    @NotEmpty(message = "Name is mandatory.")
    private String name;

    @Positive(message = "Value should be bigger than zero.")
    private BigDecimal value;

    @NotEmpty(message = "Category is mandatory.")
    @ManyToOne
    @JoinColumn(name = "category_fk")
    private Category category;

    @Column(name = "transactions_date", columnDefinition = "TIMESTAMP")
    @NotNull(message = "DateTime is mandatory.")
    // always convert to offset utc now
    private OffsetDateTime dateTime;

    @Size(max = 500, message = "Description should be lower than 500 chars.")
    private String description;
}
