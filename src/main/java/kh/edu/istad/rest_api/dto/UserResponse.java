package kh.edu.istad.rest_api.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        Boolean isActive) { }
