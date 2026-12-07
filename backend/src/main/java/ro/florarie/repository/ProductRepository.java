package ro.florarie.repository;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.florarie.entity.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySlug(String slug);
    List<Product> findByActiveTrue();
    List<Product> findByCategorySlugAndActiveTrue(String categorySlug);
    List<Product> findByFeaturedTrueAndActiveTrue();

    @Query("""
            SELECT p FROM Product p
            WHERE p.active = true
              AND (:categorySlug = '' OR p.category.slug = :categorySlug)
              AND LOWER(p.name) LIKE :searchPattern
              AND p.price >= :minPrice
              AND p.price <= :maxPrice
            """)
    List<Product> searchProducts(
            @Param("categorySlug") String categorySlug,
            @Param("searchPattern") String searchPattern,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            Sort sort
    );
}