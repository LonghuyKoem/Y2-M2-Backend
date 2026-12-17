package kh.edu.istad.rest_api.dto;

import org.springframework.data.domain.Sort;

public record FilterByCategoryName(
        String name,
        Sort sort
) {
}
