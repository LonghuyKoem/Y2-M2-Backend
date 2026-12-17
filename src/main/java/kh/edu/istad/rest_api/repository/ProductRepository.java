package kh.edu.istad.rest_api.repository;

import kh.edu.istad.rest_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
    SELECT p
    FROM Product As p
    WHERE p.isAvailable = ?1 AND p.quantity >= ?2
""")
    List<Product> findAvailableProducts(Boolean isAvailable, Integer quantity);
}
