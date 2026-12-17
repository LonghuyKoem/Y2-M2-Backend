package kh.edu.istad.restapi.repository;


import kh.edu.istad.restapi.model.Product;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Slf4j
public class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;
    @Test
    void testFindAvailableProducts(){
        List<Product> products = productRepository.findAvailableProducts(
                true,
                10
        );

        products.forEach(product -> {
            IO.println("Products Found: " + product.getId() + " - " + product.getName());
        });
    }
}
