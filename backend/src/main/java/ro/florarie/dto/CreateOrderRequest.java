package ro.florarie.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CreateOrderRequest(
        @NotBlank(message = "Numele este obligatoriu.")
        @Size(min = 2, max = 120, message = "Numele trebuie sa aiba intre 2 si 120 de caractere.")
        String customerName,

        @NotBlank(message = "Email-ul este obligatoriu.")
        @Email(message = "Adresa de email nu este valida.")
        String customerEmail,

        @NotBlank(message = "Numarul de telefon este obligatoriu.")
        @Size(min = 9, max = 30, message = "Numarul de telefon trebuie sa aiba intre 9 si 30 de caractere.")
        String customerPhone,

        @NotBlank(message = "Adresa de livrare este obligatorie.")
        @Size(min = 5, max = 300, message = "Adresa de livrare trebuie sa aiba intre 5 si 300 de caractere.")
        String shippingAddress,

        @NotBlank(message = "Metoda de livrare este obligatorie.")
        String deliveryMethod,

        @NotBlank(message = "Metoda de plata este obligatorie.")
        String paymentMethod,

        @NotEmpty(message = "Cosul de cumparaturi nu poate fi gol.")
        @Valid
        List<OrderItemRequest> items,

        String couponCode
) {}