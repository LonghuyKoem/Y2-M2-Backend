package kh.edu.istad.rest_api.service;

import kh.edu.istad.rest_api.dto.ProductResponse;
import kh.edu.istad.rest_api.model.Product;

import java.util.List;

public interface ProductService {
    List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity);
}
