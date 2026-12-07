package ro.florarie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.florarie.entity.Category;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findBySlug(String slug);
}