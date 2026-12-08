package ro.florarie.dto;

import ro.florarie.entity.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        String orderNumber,
        String customerName,
        String customerEmail,
        String customerPhone,
        String shippingAddress,
        String deliveryMethod,
        String paymentMethod,
        OrderStatus status,
        BigDecimal subtotal,
        String coupoCode,
        BigDecimal discountAmount,
        BigDecimal shippingCost,
        BigDecimal total,
        LocalDateTime createdAt,
        List<OrderItemResponse> items
) {}