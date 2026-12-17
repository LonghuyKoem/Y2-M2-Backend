package kh.edu.istad.rest_api.mapper;

import kh.edu.istad.rest_api.dto.CategoryResponse;
import kh.edu.istad.rest_api.model.Category;
import kh.edu.istad.rest_api.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse mapCategoryToCategoryResponse(Category category);
}
