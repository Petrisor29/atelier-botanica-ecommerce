package ro.florarie.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Numele complet este obligatoriu.")
        @Size(min = 2, max = 120, message = "Numele trebuie sa aiba intre 2 si 120 de caractere.")
        String fullName,

        @NotBlank(message = "Email-ul este obligatoriu.")
        @Email(message = "Adresa de email nu este valida.")
        String email,

        @NotBlank(message = "Parola este obligatorie.")
        @Size(min = 6, max = 100, message = "Parola trebuie sa aiba cel putin 6 caractere.")
        String password
) {}