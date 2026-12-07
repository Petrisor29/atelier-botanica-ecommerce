package ro.florarie.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.florarie.dto.CategoryDto;
import ro.florarie.dto.ProductDto;
import ro.florarie.service.CatalogService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatalogController {

    private final CatalogService catalogService;

    @GetMapping("/categories")
    public List<CategoryDto> getCategories() {
        return catalogService.getAllCategories();
    }

    @GetMapping("/products")
    public List<ProductDto> getProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false, defaultValue = "newest") String sort
    ) {
        return catalogService.getProducts(category, search, minPrice, maxPrice, sort);
    }

    @GetMapping("/products/featured")
    public List<ProductDto> getFeaturedProducts() {
        return catalogService.getFeaturedProducts();
    }

    @GetMapping("/products/{slug}")
    public ProductDto getProductBySlug(@PathVariable String slug) {
        return catalogService.getProductBySlug(slug);
    }
}