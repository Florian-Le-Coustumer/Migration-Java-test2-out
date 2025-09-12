package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

package com.knf.dev.librarymanagementsystem;

import org.springframework.stereotype.Controller;

@Controller
public class AuthorController {
    
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    package com.knf.dev.librarymanagementsystem;

    public class AuthorController {
        private final AuthorService authorService;

        public AuthorController(AuthorService authorService) {
            this.authorService = authorService;
        }
    }

        function createAuthor(author, result, model) {
            // Check for validation errors
            if (result.hasErrors()) {
                // Return the view name to display the form again
                return "add-author";
            }

            // Call the service to create the author
            authorService.createAuthor(author);

            // Retrieve all authors and add to the model
            model.addAttribute("author", authorService.findAllAuthors());

            // Redirect to the authors list view
            return "redirect:/authors";
        }

        @RequestMapping(value = "/authors/{id}", method = RequestMethod.DELETE)
        public String deleteAuthor(@PathVariable Long id, Model model) {
            authorService.deleteAuthor(id);
            var authorsList = authorService.findAllAuthors();
            model.addAttribute("author", authorsList);
            return "redirect:/authors";
        }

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

    public String findAuthorById(Long id, Model model) {
        var authorObject = authorService.findAuthorById(id);
        model.addAttribute("author", authorObject);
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

        public String updateAuthor(@PathVariable("id") Long id, Author author, BindingResult result, Model model) {
            if (result.hasErrors()) {
                author.setId(id);  // Set the ID of the author object to the provided id
                return "update-author";  // Return view name to display the form with errors
            }
            authorService.updateAuthor(author);  // Update the author in the database
            List<Author> allAuthors = authorService.findAllAuthors();
            model.addAttribute("author", allAuthors);  // Add the list of authors to the model
            return "redirect:/authors";  // Redirect to the authors list page
        }
}