package kh.edu.istad.rest_api.repository;

import kh.edu.istad.rest_api.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Integer> {
}
