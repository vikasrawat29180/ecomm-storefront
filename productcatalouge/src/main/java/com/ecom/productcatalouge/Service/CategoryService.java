package com.ecom.productcatalouge.Service;

import com.ecom.productcatalouge.model.Category;
import com.ecom.productcatalouge.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }



    public List<Category> getAllCategories() {
   return categoryRepository.findAll();


    }
}
