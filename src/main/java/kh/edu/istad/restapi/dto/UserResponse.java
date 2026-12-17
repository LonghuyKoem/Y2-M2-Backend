package kh.edu.istad.restapi.dto;

import lombok.Builder;

import java.util.UUID;


public record UserResponse(
        UUID id,
        String name,
        Boolean isActive) { }
