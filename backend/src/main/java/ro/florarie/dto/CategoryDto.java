package ro.florarie.dto;

public record CategoryDto(
        Long id,
        String name,
        String slug,
        String description
) {}
