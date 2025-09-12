package com.knf.dev.librarymanagementsystem.service;

import java.util.List;
import com.knf.dev.librarymanagementsystem.entity.Category;

package com.knf.dev.librarymanagementsystem;

import java.util.List;

public interface CategoryService {

    List<Category> findAllCategories();

    Category findCategoryById(Long id);

    void createCategory(Category category);

    void updateCategory(Category category);

    void deleteCategory(Long id);
}