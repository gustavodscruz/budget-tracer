package com.gustavodscruz.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@Entity
@Table(name = "but_users")
@NoArgsConstructor
public class User extends PanacheEntity {
    @NotNull(message = "Password is mandatory.")
    private String password;
    @Email(message = "Email should be in a valid format.")
    private String email;
    @Size(max = 100, message = "Username should be lower than 100 chars.")
    private String username;
}
