package ro.florarie.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CouponValidateRequest(
        @NotBlank(message = "Codul cuponului este obligatoriu.")
        String code,

        @NotNull(message = "Subtotalul este obligatoriu.")
        @DecimalMin(value = "0.01", message = "Subtotalul trebuie sa fie pozitiv.")
        BigDecimal subtotal
) {}