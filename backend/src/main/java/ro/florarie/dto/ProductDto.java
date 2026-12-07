package ro.florarie.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDto(
        Long id,
        String name,
        String slug,
        String description,
        BigDecimal price,
        BigDecimal previousPrice30d,
        Integer discountPercent,
        Integer stock,
        String imageUrl,
        Boolean featured,
        String categoryName,
        String categorySlug,
        LocalDateTime createdAt
) {}