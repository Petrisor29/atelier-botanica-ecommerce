package ro.florarie.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderItemRequest(
        @NotNull(message = "ID-ul produsului este obligatoriu.")
        Long productId,

        @NotNull(message = "Cantitatea este obligatorie.")
        @Min(value = 1, message = "Cantitatea trebuie sa fie cel putin 1.")
        Integer quantity
) {}