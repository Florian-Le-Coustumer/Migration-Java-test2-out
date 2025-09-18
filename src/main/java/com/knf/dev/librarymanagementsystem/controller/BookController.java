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

        public BookController(PublisherService publisherService, CategoryService categoryService, BookService bookService, AuthorService authorService) {
            this.publisherService = publisherService;
            this.categoryService = categoryService;
            this.bookService = bookService;
            this.authorService = authorService;
        }

    @RequestMapping("/add-book")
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

    @RequestMapping("/books")
    public String findAllBooks(Model model, Optional<Integer> page, Optional<Integer> size) {
        int currentPage = page.orElse(1);
        int pageSize = size.orElse(5);
        var bookPage = bookService.findPaginated(PageRequest.of(currentPage - 1, pageSize));
        model.addAttribute("books", bookPage);
        int totalPages = bookPage.getTotalPages();
        if (totalPages > 0) {
            var pageNumbers = IntStream.rangeClosed(1, totalPages).boxed().collect(Collectors.toList());
            model.addAttribute("pageNumbers", pageNumbers);
        }
        return "list-books";
    }

    @RequestMapping("/book/{id}")
    public String findBookById(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findBookById(id));
        return "list-book";
    }

    @RequestMapping(value = "/searchBook", method = {RequestMethod.GET, RequestMethod.POST})
    public String searchBook(@Param("keyword") String keyword, Model model) {
        model.addAttribute("books", bookService.searchBooks(keyword));
        model.addAttribute("keyword", keyword);
        return "list-books";
    }

    @GetMapping("/create")
    public String showCreateForm(Book book, Model model) {
        model.addAttribute("categories", categoryService.findAllCategories());
        model.addAttribute("authors", authorService.findAllAuthors());
        model.addAttribute("publishers", publisherService.findAllPublishers());
        return "add-book";
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        var book = bookService.findBookById(id);
        model.addAttribute("book", book);
        return "update-book";
    }

    @RequestMapping(value = "/books/{id}", method = RequestMethod.PUT)
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book, BindingResult result, Model model) {
        if (result.hasErrors()) {
            book.setId(id);
            return "update-book";
        }

        bookService.updateBook(book);
        model.addAttribute("book", bookService.findAllBooks());
        return "redirect:/books";
    }
}