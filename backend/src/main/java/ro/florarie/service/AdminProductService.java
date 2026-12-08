package ro.florarie.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ro.florarie.dto.ProductDto;
import ro.florarie.dto.ProductRequest;
import ro.florarie.entity.Category;
import ro.florarie.entity.Product;
import ro.florarie.repository.CategoryRepository;
import ro.florarie.repository.ProductRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<ProductDto> getAllProductsAdmin() {
        return productRepository.findAll().stream()
                .map(this::toProductDto)
                .toList();
    }

    @Transactional
    public ProductDto createProduct(ProductRequest request) {
        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria nu a fost gasita."));

        if (productRepository.findBySlug(request.slug().trim()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Exista deja un produs cu acest slug.");
        }

        Product product = Product.builder()
                .category(category)
                .name(request.name().trim())
                .slug(request.slug().trim())
                .description(request.description().trim())
                .price(request.price())
                .previousPrice30d(request.previousPrice30d())
                .stock(request.stock())
                .imageUrl(request.imageUrl().trim())
                .featured(request.featured() != null && request.featured())
                .active(request.active() == null || request.active())
                .build();

        return toProductDto(productRepository.save(product));
    }

    @Transactional
    public ProductDto updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produsul nu a fost gasit."));

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria nu a fost gasita."));

        product.setCategory(category);
        product.setName(request.name().trim());
        product.setSlug(request.slug().trim());
        product.setDescription(request.description().trim());
        product.setPrice(request.price());
        product.setPreviousPrice30d(request.previousPrice30d());
        product.setStock(request.stock());
        product.setImageUrl(request.imageUrl().trim());
        if (request.featured() != null) {
            product.setFeatured(request.featured());
        }
        if (request.active() != null) {
            product.setActive(request.active());
        }

        return toProductDto(productRepository.save(product));
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produsul nu a fost gasit."));
        // Soft delete pentru a pastra integritatea comenzilor existente
        product.setActive(false);
        productRepository.save(product);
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