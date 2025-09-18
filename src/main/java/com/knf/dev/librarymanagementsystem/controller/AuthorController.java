package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // Additional methods for handling HTTP requests will be defined here
    // These methods will utilize authorService for their operations
    // Error handling mechanisms should be considered in these methods
    // Unit tests should be written to verify the interactions with authorService
    // JavaDoc comments should be added to describe the class and methods

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @RequestMapping(value = "/authors", method = RequestMethod.POST)
    public String createAuthor(Author author, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-author";
        }
        authorService.createAuthor(author);
        model.addAttribute("author", authorService.findAllAuthors());
        return "redirect:/authors";
    }

    @RequestMapping(value = "/authors/{id}", method = RequestMethod.DELETE)
    public String deleteAuthor(@PathVariable Long id, Model model) {
        authorService.deleteAuthor(id);
        var authorsList = authorService.findAllAuthors();
        model.addAttribute("author", authorsList);
        return "redirect:/authors";
    }

    @RequestMapping("/authors")
    public String findAllAuthors(Model model, Optional<Integer> page, Optional<Integer> size) {
        int currentPage = page.orElse(1);
        int pageSize = size.orElse(5);
        
        var bookPage = authorService.findPaginated(PageRequest.of(currentPage - 1, pageSize));
        
        model.addAttribute("authors", bookPage);
        
        int totalPages = bookPage.getTotalPages();
        
        if (totalPages > 0) {
            var pageNumbers = IntStream.rangeClosed(1, totalPages).boxed().collect(Collectors.toList());
            model.addAttribute("pageNumbers", pageNumbers);
        }
        
        return "list-authors";
    }

    @RequestMapping(value = "/author/{id}", method = RequestMethod.GET)
    public String findAuthorById(@PathVariable Long id, Model model) {
        var author = authorService.findAuthorById(id);
        model.addAttribute("author", author);
        return "list-author";
    }

    @GetMapping("/addAuthor")
    public String showCreateForm(Author author) {
        return "add-author";
    }

    @GetMapping("/updateAuthor/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        var author = authorService.findAuthorById(id);
        model.addAttribute("author", author);
        return "update-author";
    }

    @RequestMapping(value = "/authors/{id}", method = RequestMethod.PUT)
    public String updateAuthor(@PathVariable("id") Long id, Author author, BindingResult result, Model model) {
        if (result.hasErrors()) {
            author.setId(id);
            return "update-author";
        }
        authorService.updateAuthor(author);
        model.addAttribute("author", authorService.findAllAuthors());
        return "redirect:/authors";
    }
}