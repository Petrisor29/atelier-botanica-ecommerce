package ro.florarie.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ro.florarie.dto.CategoryDto;
import ro.florarie.dto.ProductDto;
import ro.florarie.entity.Category;
import ro.florarie.entity.Product;
import ro.florarie.repository.CategoryRepository;
import ro.florarie.repository.ProductRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CatalogService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(this::toCategoryDto)
                .toList();
    }

    public List<ProductDto> getFeaturedProducts() {
        return productRepository.findByFeaturedTrueAndActiveTrue().stream()
                .map(this::toProductDto)
                .toList();
    }

    public List<ProductDto> getProducts(String categorySlug, String search, BigDecimal minPrice, BigDecimal maxPrice, String sortBy) {
        String safeCategory = (categorySlug == null) ? "" : categorySlug.trim();
        String searchPattern = (search == null || search.isBlank())
                ? "%"
                : "%" + search.trim().toLowerCase() + "%";
        BigDecimal safeMin = (minPrice == null) ? BigDecimal.ZERO : minPrice;
        BigDecimal safeMax = (maxPrice == null) ? new BigDecimal("999999.99") : maxPrice;

        Sort sort = resolveSort(sortBy);

        return productRepository.searchProducts(safeCategory, searchPattern, safeMin, safeMax, sort).stream()
                .map(this::toProductDto)
                .toList();
    }

    public ProductDto getProductBySlug(String slug) {
        Product product = productRepository.findBySlug(slug)
                .filter(Product::getActive)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produsul nu a fost gasit."));
        return toProductDto(product);
    }

    private Sort resolveSort(String sortBy) {
        if (sortBy == null) {
            return Sort.by(Sort.Direction.DESC, "createdAt");
        }
        return switch (sortBy) {
            case "price_asc" -> Sort.by(Sort.Direction.ASC, "price");
            case "price_desc" -> Sort.by(Sort.Direction.DESC, "price");
            default -> Sort.by(Sort.Direction.DESC, "createdAt");
        };
    }

    private CategoryDto toCategoryDto(Category c) {
        return new CategoryDto(c.getId(), c.getName(), c.getSlug(), c.getDescription());
    }

    private ProductDto toProductDto(Product p) {
        Integer discountPercent = null;
        if (p.getPreviousPrice30d() != null && p.getPreviousPrice30d().compareTo(p.getPrice()) > 0) {
            BigDecimal diff = p.getPreviousPrice30d().subtract(p.getPrice());
            discountPercent = diff.multiply(BigDecimal.valueOf(100))
                    .divide(p.getPreviousPrice30d(), 0, RoundingMode.HALF_UP)
                    .intValue();
        }

        return new ProductDto(
                p.getId(),
                p.getName(),
                p.getSlug(),
                p.getDescription(),
                p.getPrice(),
                p.getPreviousPrice30d(),
                discountPercent,
                p.getStock(),
                p.getImageUrl(),
                p.getFeatured(),
                p.getCategory().getName(),
                p.getCategory().getSlug(),
                p.getCreatedAt()
        );
    }
}
