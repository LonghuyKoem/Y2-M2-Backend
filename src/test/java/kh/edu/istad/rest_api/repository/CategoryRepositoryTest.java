package kh.edu.istad.rest_api.repository;

import kh.edu.istad.rest_api.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testUpdateIconCategories(){
        Integer id = 1;
        String icon = "Electronics.icon";
        categoryRepository.updateCategoryIcon(id, icon);
    }
    @Test
    void testUpdateNameCategories(){
        Integer id = 1;
        String name = "Electronics";
        categoryRepository.updateCategoryName(id, name);
    }

    @Test
    void testFilterCategories(){
        String name = "nic";
        Sort sort = Sort.by(Sort.Direction.ASC, "id","name");
        List<Category> categories = categoryRepository.filterCategories(name, sort);
        categories.forEach( category ->{
            IO.println("Category Found: " + category.getId() + " _ " + category.getName());
        });
    }
}
