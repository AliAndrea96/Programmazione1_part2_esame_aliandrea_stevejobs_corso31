package com.dsbd.project.security;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

/**
 * DTO utilizzato per le richieste di Login (POST /login).
 * Contiene solo le credenziali necessarie.
 */
public class BasicAuthRequest {

    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "Formato email non valido")
    private String email;

    @NotBlank(message = "La password è obbligatoria")
    private String password;

    // Costruttori, Getter e Setter

    public BasicAuthRequest() {}

    public BasicAuthRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
