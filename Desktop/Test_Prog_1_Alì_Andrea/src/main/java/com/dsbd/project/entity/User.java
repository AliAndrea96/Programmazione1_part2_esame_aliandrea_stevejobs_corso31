package com.dsbd.project.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    // Ho cambiato @NotNull con @NotBlank per le stringhe, che è più specifico
    @NotBlank(message = "The name parameter must not be blank!")
    private String name;

    @NotBlank(message = "The email parameter must not be blank!")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "The password parameter must not be blank!")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    // Qui manteniamo @NotNull perché BigDecimal può essere nullo
    @NotNull
    private BigDecimal credit = BigDecimal.ZERO;

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> roles;

    // --- GETTER E SETTER ---

    public Integer getId() {
        return id;
    }

    public User setId(Integer id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public User setName(String name) {
        this.name = name;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public User setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public User setPassword(String password) {
        this.password = password;
        return this;
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public User setCredit(BigDecimal credit) {
        if (credit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Il credito non può essere negativo.");
        }
        this.credit = credit;
        return this;
    }

    public List<String> getRoles() {
        return roles;
    }

    public User setRoles(List<String> roles) {
        this.roles = roles;
        return this;
    }
}
