package kh.edu.istad.rest_api.repository;

import kh.edu.istad.rest_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
