package kh.edu.istad.rest_api.dto;



public record UserCreateRequest(
        String name,
        String username,
        String password
) {
}
