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

@Controller
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @RequestMapping(value = "/categories", method = RequestMethod.POST)
    public String createCategory(Category category, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-category";
        }

        categoryService.createCategory(category);

        model.addAttribute("category", categoryService.findAllCategories());
        
        return "redirect:/categories";
    }

    @RequestMapping("/remove-category/{id}")
    public String deleteCategory(@PathVariable Long id, Model model) {
        categoryService.deleteCategory(id);
        model.addAttribute("category", categoryService.findAllCategories());
        return "redirect:/categories";
    }

    @RequestMapping("/categories")
    public String findAllCategories(Model model) {
        var categoriesList = categoryService.findAllCategories();
        model.addAttribute("categories", categoriesList);
        return "list-categories";
    }

    @RequestMapping(value = "/category/{id}", method = RequestMethod.GET)
    public String findCategoryById(@PathVariable Long id, Model model) {
        var category = categoryService.findCategoryById(id);
        model.addAttribute("category", category);
        return "list-category";
    }

    @GetMapping("/addCategory")
    public String showCreateForm(Category category) {
        return "add-category";
    }

    @GetMapping("/categories/{id}/update")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        var categoryObject = categoryService.findCategoryById(id);
        model.addAttribute("category", categoryObject);
        return "update-category";
    }

    @RequestMapping(value = "/categories/{id}", method = RequestMethod.PUT)
    public String updateCategory(@PathVariable("id") Long id, Category category, BindingResult result, Model model) {
        if (result.hasErrors()) {
            category.setId(id);
            return "update-category";
        }

        categoryService.updateCategory(category);
        model.addAttribute("category", categoryService.findAllCategories());
        return "redirect:/categories";
    }
}