package com.gustavodscruz.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@NoArgsConstructor
@Table(name = "but_categories")
@Getter
@Setter
@Builder
public class Category extends PanacheEntity {

    @NotEmpty(message = "Name is mandatory.")
    private String name;
    @Column(name = "category_type")
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Type is mandatory.")
    private CategoryType type;
}
