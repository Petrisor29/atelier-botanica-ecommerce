package ro.florarie.dto;

import ro.florarie.entity.DiscountType;

import java.math.BigDecimal;

public record CouponValidateResponse(
        String code,
        DiscountType discountType,
        BigDecimal discountValue,
        BigDecimal discountAmount,
        String message
) {}