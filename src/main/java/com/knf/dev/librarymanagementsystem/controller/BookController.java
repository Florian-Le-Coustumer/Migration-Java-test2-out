package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.PageRequest;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.example.librarymanagementsystem.service.BookService;
import com.example.librarymanagementsystem.service.AuthorService;
import com.example.librarymanagementsystem.service.CategoryService;
import com.example.librarymanagementsystem.service.PublisherService;
import com.example.librarymanagementsystem.entity.Book;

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

    @RequestMapping("/remove-book/{id}")
    public String deleteBook(@PathVariable Long id, Model model) {
        bookService.deleteBook(id);
        model.addAttribute("book", bookService.findAllBooks());
        return "redirect:/books";
    }

    @RequestMapping(value = {"/books", "/"})
    public String findAllBooks(Model model, Optional<Integer> page, Optional<Integer> size) {
        int currentPage = page.orElse(1);
        int pageSize = size.orElse(5);

        var bookPage = bookService.findPaginated(PageRequest.of(currentPage - 1, pageSize));
        model.addAttribute("books", bookPage);

        int totalPages = bookPage.getTotalPages();
        if (totalPages > 0) {
            var pageNumbers = IntStream.rangeClosed(1, totalPages)
                                       .boxed()
                                       .toList();
            model.addAttribute("pageNumbers", pageNumbers);
        }

        return "list-books";
    }

    @RequestMapping(value = "/book/{id}", method = RequestMethod.GET)
    public String findBookById(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findBookById(id));
        return "list-book";
    }

    @RequestMapping(value = "/searchBook", method = RequestMethod.GET)
    public String searchBook(@RequestParam String keyword, Model model) {
        model.addAttribute("books", bookService.searchBooks(keyword));
        model.addAttribute("keyword", keyword);
        return "list-books";
    }

    @GetMapping("/add")
    public String showCreateForm(Book book, Model model) {
        model.addAttribute("categories", categoryService.findAllCategories());
        model.addAttribute("authors", authorService.findAllAuthors());
        model.addAttribute("publishers", publisherService.findAllPublishers());
        return "add-book";
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("book", bookService.findBookById(id));
        return "update-book";
    }

    @PostMapping("/update-book/{id}")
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