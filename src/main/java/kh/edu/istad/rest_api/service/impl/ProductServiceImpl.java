package kh.edu.istad.rest_api.service.impl;

import kh.edu.istad.rest_api.dto.ProductResponse;
import kh.edu.istad.rest_api.mapper.ProductMapper;
import kh.edu.istad.rest_api.model.Product;
import kh.edu.istad.rest_api.repository.ProductRepository;
import kh.edu.istad.rest_api.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findAvailableProducts(Boolean isAvailable, Integer quantity) {
        return productRepository.findAvailableProducts(isAvailable, quantity).stream().map(
                productMapper::mapProductToProductResponse
        ).toList();
    }
}
