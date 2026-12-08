package ro.florarie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.florarie.entity.Coupon;

import java.util.Optional;

public interface CouponRepository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCodeIgnoreCase(String code);
    boolean existsByCodeIgnoreCase(String code);
}