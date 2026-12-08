package ro.florarie.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.florarie.dto.CouponValidateRequest;
import ro.florarie.dto.CouponValidateResponse;
import ro.florarie.service.CouponService;

@RestController
@RequestMapping("/api/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

    @PostMapping("/validate")
    public CouponValidateResponse validateCoupon(@Valid @RequestBody CouponValidateRequest request) {
        return couponService.validateCoupon(request.code(), request.subtotal());
    }
}