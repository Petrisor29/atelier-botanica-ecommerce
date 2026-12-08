package ro.florarie.dto;

import jakarta.validation.constraints.NotNull;
import ro.florarie.entity.OrderStatus;

public record UpdateOrderStatusRequest(
        @NotNull(message = "Statusul comenzii este obligatoriu.")
        OrderStatus status
) {}