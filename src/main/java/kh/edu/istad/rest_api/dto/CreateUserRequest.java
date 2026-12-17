package kh.edu.istad.rest_api.dto;

public record CreateUserRequest(
        String name,
        String username,
        String password
) {
}
