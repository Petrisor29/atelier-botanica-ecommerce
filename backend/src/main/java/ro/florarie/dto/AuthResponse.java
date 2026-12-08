package ro.florarie.dto;

import ro.florarie.entity.Role;

public record AuthResponse(
        String token,
        String email,
        String fullName,
        Role role
) {}