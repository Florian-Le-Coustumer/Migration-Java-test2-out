package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import com.knf.dev.librarymanagementsystem.entity.Category;
import com.knf.dev.librarymanagementsystem.service.CategoryService;

package com.knf.dev.librarymanagementsystem;

import org.springframework.stereotype.Controller;

@Controller
public class CategoryController {
    
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    package com.knf.dev.librarymanagementsystem;

    public class CategoryController {
        private final CategoryService categoryService;

        public CategoryController(CategoryService categoryServiceParameter) {
            this.categoryService = categoryServiceParameter;
        }
    }

        // Method: createCategory
        Function createCategory(Category category, BindingResult result, Model model) 
            // Check if there are validation errors
            If result has errors Then
                // Return the view name to display the form again
                Return "add-category"
            End If

            // Call the service to create the category
            categoryService.createCategory(category)

            // Update the model with all categories
            model.addAttribute("category", categoryService.findAllCategories())

            // Redirect to the categories list
            Return "redirect:/categories"
        End Function

    public String deleteCategory(Long id, Model model) {
        categoryService.deleteCategory(id);
        var updatedCategories = categoryService.findAllCategories();
        model.addAttribute("category", updatedCategories);
        return "redirect:/categories";
    }

    @RequestMapping("/categories")
    public String findAllCategories(Model model) {
        model.addAttribute("categories", categoryService.findAllCategories());
        return "list-categories";
    }

        @RequestMapping(value = "/category/{id}", method = RequestMethod.GET)
        public String findCategoryById(@PathVariable Long id, Model model) {
            var categoryObject = categoryService.findCategoryById(id);
            model.addAttribute("category", categoryObject);
            return "list-category";
        }

    @GetMapping("/addCategory")
    String showCreateForm(Category category) {
        return "add-category";
    }

        @GetMapping("/categories/{id}/update")
        public String showUpdateForm(@PathVariable Long id, Model model) {
            var category = categoryService.findCategoryById(id);
            model.addAttribute("category", category);
            return "update-category";
        }

        String updateCategory(Long id, Category category, BindingResult result, Model model) {
            if (result.hasErrors()) {
                category.setId(id);
                return "update-category";
            }

            categoryService.updateCategory(category);
            model.addAttribute("category", categoryService.findAllCategories());
            return "redirect:/categories";
        }
}