package ro.florarie.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(
        @NotNull(message = "Categoria este obligatorie.")
        Long categoryId,

        @NotBlank(message = "Numele produsului este obligatoriu.")
        @Size(min = 2, max = 150, message = "Numele trebuie sa aiba intre 2 si 150 de caractere.")
        String name,

        @NotBlank(message = "Slug-ul este obligatoriu.")
        @Size(min = 2, max = 170)
        String slug,

        @NotBlank(message = "Descrierea este obligatorie.")
        String description,

        @NotNull(message = "Pretul este obligatoriu.")
        @DecimalMin(value = "0.01", message = "Pretul trebuie sa fie pozitiv.")
        BigDecimal price,

        @DecimalMin(value = "0.01", message = "Pretul anterior trebuie sa fie pozitiv.")
        BigDecimal previousPrice30d,

        @NotNull(message = "Stocul este obligatoriu.")
        @Min(value = 0, message = "Stocul nu poate fi negativ.")
        Integer stock,

        @NotBlank(message = "URL-ul imaginii este obligatoriu.")
        String imageUrl,

        Boolean featured,
        Boolean active
) {}