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

    public void createCategory(Category category) {
        try {
            categoryRepository.save(category);
        } catch (Exception e) {
            // Handle exceptions
        }
    }

    public Optional<Category> getCategoryById(Long id) {
        try {
            return categoryRepository.findById(id);
        } catch (Exception e) {
            // Handle exceptions
            return Optional.empty();
        }
    }

    public void updateCategory(Category category) {
        try {
            categoryRepository.save(category);
        } catch (Exception e) {
            // Handle exceptions
        }
    }

    public void deleteCategory(Long id) {
        try {
            categoryRepository.deleteById(id);
        } catch (Exception e) {
            // Handle exceptions
        }
    }

    package com.knf.dev.librarymanagementsystem;

    public class CategoryServiceImpl {
        private final CategoryRepository categoryRepository;

        public CategoryServiceImpl(CategoryRepository categoryRepositoryParameter) {
            this.categoryRepository = categoryRepositoryParameter;
        }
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

    @Service
    public class CategoryService {

        @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
        public List<Category> findAllCategories() {
            List<Category> categories = categoryRepository.findAll();
            return categories;
        }
    }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public Category findCategoryById(Long id) {
        Optional<Category> categoryOptional = categoryRepository.findById(id);
        if (categoryOptional.isEmpty()) {
            throw new NotFoundException(String.format("Category not found with ID %d", id));
        }
        return categoryOptional.get();
    }

    @Override
    public void updateCategory(Category category) {
        categoryRepository.save(category);
    }
}