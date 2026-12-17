package kh.edu.istad.rest_api.mapper;

import kh.edu.istad.rest_api.dto.ProductResponse;
import kh.edu.istad.rest_api.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse mapProductToProductResponse(Product product);
}
