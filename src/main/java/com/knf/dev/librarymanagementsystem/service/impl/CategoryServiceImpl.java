package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.knf.dev.librarymanagementsystem.repository.CategoryRepository;
import com.knf.dev.librarymanagementsystem.entity.Category;
import com.knf.dev.librarymanagementsystem.exception.NotFoundException;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // Method Implementations
    // For each method defined in CategoryService interface
    // Implement method
    // Business logic to interact with categoryRepository
    // Perform operations like create, read, update, delete on categories
    // Handle exceptions that may occur

        public CategoryServiceImpl(CategoryRepository categoryRepositoryParameter) {
            this.categoryRepository = categoryRepositoryParameter;
        }

    @Override
    public void createCategory(Category category) {
        categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        var category = categoryRepository.findById(id);
        if (category.isEmpty()) {
            throw new NotFoundException(String.format("Category not found with ID %d", id));
        }
        categoryRepository.deleteById(category.get().getId());
    }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    @Override
    public List<Category> findAllCategories() {
        return categoryRepository.findAll();
    }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public Category findCategoryById(Long id) {
        Optional<Category> categoryOptional = categoryRepository.findById(id);
        return categoryOptional.orElseThrow(() -> 
            new NotFoundException(String.format("Category not found with ID %d", id))
        );
    }

    @Override
    public void updateCategory(Category category) {
        categoryRepository.save(category);
    }
}