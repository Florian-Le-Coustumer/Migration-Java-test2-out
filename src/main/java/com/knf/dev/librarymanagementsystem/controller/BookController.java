package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

package com.knf.dev.librarymanagementsystem;

import org.springframework.stereotype.Controller;

@Controller
public class BookController {
    
    private final BookService bookService;
    private final AuthorService authorService;
    private final CategoryService categoryService;
    private final PublisherService publisherService;

    public BookController(BookService bookService, AuthorService authorService, CategoryService categoryService, PublisherService publisherService) {
        this.bookService = bookService;
        this.authorService = authorService;
        this.categoryService = categoryService;
        this.publisherService = publisherService;
    }

    // Methods to handle HTTP requests will be defined here
    // Each method will use the service fields to perform business logic
    // Annotations like @GetMapping and @PostMapping will be used to map methods to URL endpoints

    // Error handling mechanisms will be implemented to manage exceptions during service interactions

    // Return types for methods will be defined, such as ResponseEntity or ModelAndView

    package com.knf.dev.librarymanagementsystem;

    public class BookController {

        private final PublisherService publisherService;
        private final CategoryService categoryService;
        private final BookService bookService;
        private final AuthorService authorService;

        public BookController(PublisherService publisherService, CategoryService categoryService, BookService bookService, AuthorService authorService) {
            this.publisherService = publisherService;
            this.categoryService = categoryService;
            this.bookService = bookService;
            this.authorService = authorService;
        }
    }

    @RequestMapping(value = "/books", method = RequestMethod.POST)
    public String createBook(Book book, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-book";
        }

        bookService.createBook(book);
        model.addAttribute("book", bookService.findAllBooks());
        return "redirect:/books";
    }

    public String deleteBook(Long id, Model model) {
        bookService.deleteBook(id);
        model.addAttribute("book", bookService.findAllBooks());
        return "redirect:/books";
    }

        // Method: findAllBooks
        Function findAllBooks(Model model, Optional<Integer> page, Optional<Integer> size) -> String

            // Set default values for pagination
            currentPage = page.orElse(1) // If page is not provided, default to 1
            pageSize = size.orElse(5)     // If size is not provided, default to 5

            // Retrieve paginated list of books
            bookPage = bookService.findPaginated(PageRequest.of(currentPage - 1, pageSize))

            // Add the paginated book list to the model
            model.addAttribute("books", bookPage)

            // Calculate total number of pages
            totalPages = bookPage.getTotalPages()

            // Check if there are pages available
            If totalPages > 0 Then
                // Generate a list of page numbers from 1 to totalPages
                pageNumbers = IntStream.rangeClosed(1, totalPages).boxed().collect(Collectors.toList())
                // Add the list of page numbers to the model
                model.addAttribute("pageNumbers", pageNumbers)
            End If

            // Return the view name to render the list of books
            Return "list-books"
        End Function

    @RequestMapping(value = "/book/{id}", method = RequestMethod.GET)
    public String findBookById(@PathVariable Long id, Model model) {
        var bookObject = bookService.findBookById(id);
        model.addAttribute("book", bookObject);
        return "list-book";
    }

        @RequestMapping("/searchBook")
        public String searchBook(@Param("keyword") String keyword, Model model) {
            model.addAttribute("books", bookService.searchBooks(keyword));
            model.addAttribute("keyword", keyword);
            return "list-books";
        }

        public String showCreateForm(Book book, Model model) {
            var categories = categoryService.findAllCategories();
            model.addAttribute("categories", categories);

            var authors = authorService.findAllAuthors();
            model.addAttribute("authors", authors);

            var publishers = publisherService.findAllPublishers();
            model.addAttribute("publishers", publishers);

            return "add-book";
        }

        @GetMapping("/update/{id}")
        public String showUpdateForm(@PathVariable Long id, Model model) {
            var book = bookService.findBookById(id);
            model.addAttribute("book", book);
            return "update-book";
        }

        @RequestMapping("/books/update/{id}")
        public String updateBook(@PathVariable Long id, 
                                 @ModelAttribute Book book, 
                                 BindingResult result, 
                                 Model model) {
            if (result.hasErrors()) {
                book.setId(id);
                return "update-book";
            }

            bookService.updateBook(book);
            model.addAttribute("book", bookService.findAllBooks());
            return "redirect:/books";
        }
}