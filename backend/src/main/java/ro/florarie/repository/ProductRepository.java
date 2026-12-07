package ro.florarie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.florarie.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySlug(String slug);
    List<Product> findByActiveTrue();
    List<Product> findByCategorySlugAndActiveTrue(String categorySlug);
    List<Product> findByFeaturedTrueAndActiveTrue();
}