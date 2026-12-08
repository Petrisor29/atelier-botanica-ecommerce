package ro.florarie.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ro.florarie.dto.CouponValidateResponse;
import ro.florarie.entity.Coupon;
import ro.florarie.entity.DiscountType;
import ro.florarie.repository.CouponRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;

    @Transactional(readOnly = true)
    public CouponValidateResponse validateCoupon(String code, BigDecimal subtotal) {
        Coupon coupon = getValidCouponEntity(code, subtotal);
        BigDecimal discountAmount = calculateDiscount(coupon, subtotal);

        return new CouponValidateResponse(
                coupon.getCode(),
                coupon.getDiscountType(),
                coupon.getDiscountValue(),
                discountAmount,
                "Cupon aplicat cu succes."
        );
    }

    @Transactional
    public BigDecimal applyCouponForOrder(String code, BigDecimal subtotal) {
        Coupon coupon = getValidCouponEntity(code, subtotal);
        BigDecimal discountAmount = calculateDiscount(coupon, subtotal);

        coupon.setUsedCount(coupon.getUsedCount() + 1);
        couponRepository.save(coupon);

        return discountAmount;
    }

    private Coupon getValidCouponEntity(String code, BigDecimal subtotal) {
        Coupon coupon = couponRepository.findByCodeIgnoreCase(code.trim())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Codul de reducere nu exista."
                ));

        if (!Boolean.TRUE.equals(coupon.getActive())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Acest cupon nu mai este activ.");
        }

        if (coupon.getExpiresAt() != null && coupon.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Acest cupon a expirat.");
        }

        if (coupon.getMaxUses() != null && coupon.getUsedCount() >= coupon.getMaxUses()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Limita de utilizari pentru acest cupon a fost atinsa.");
        }

        if (coupon.getMinOrderAmount() != null && subtotal.compareTo(coupon.getMinOrderAmount()) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Comanda minima pentru acest cupon este de " + coupon.getMinOrderAmount() + " RON."
            );
        }

        return coupon;
    }

    private BigDecimal calculateDiscount(Coupon coupon, BigDecimal subtotal) {
        BigDecimal discount;
        if (coupon.getDiscountType() == DiscountType.PERCENTAGE) {
            discount = subtotal.multiply(coupon.getDiscountValue())
                    .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        } else {
            discount = coupon.getDiscountValue();
        }

        // Reducerea nu poate depasi subtotalul comenzii
        if (discount.compareTo(subtotal) > 0) {
            return subtotal;
        }
        return discount;
    }
}