package com.knf.dev.librarymanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfWriter;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToOne;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Value;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;

@SpringBootApplication
public class Application {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private BookService bookService;

    @Autowired
    private UserRepository userRepository;

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public CommandLineRunner initialCreate(BookService bookService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Create the first book
            Book book = new Book("AP1287", "Spring in Action", "CXEF12389", "Book description");
            book.addAuthors(new Author("Matt", "dummy description"));
            book.addCategories(new Category("Dummy categary"));
            book.addPublishers(new Publisher("Dummy publisher"));
            bookService.createBook(book);

            // Create the second book
            Book book1 = new Book("BP567#R", "Spring Microservices", "KCXEF12389", "Description1");
            book1.addAuthors(new Author("Maxwell", "Test description1"));
            book1.addCategories(new Category("New category"));
            book1.addPublishers(new Publisher("publisher2"));
            bookService.createBook(book1);

            // Create the third book
            Book book2 = new Book("GH67F#", "Spring Boot", "UV#JH", "description2");
            book2.addAuthors(new Author("Josh Lang", "Test description2"));
            book2.addCategories(new Category("Spring category"));
            book2.addPublishers(new Publisher("publisher3"));
            bookService.createBook(book2);

            // Create the admin user
            User user = new User("admin", passwordEncoder.encode("Temp123"), "admin@admin.in", List.of(new Role("ROLE_ADMIN")));
            userRepository.save(user);
        };
    }

    @Bean
    public CommandLineRunner initialCreate(BookService bookService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            var book = new Book("AP1287", "Spring in Action", "CXEF12389", "Book description");
            book.addAuthors(new Author("Matt", "dummy description"));
            book.addCategories(new Category("Dummy categary"));
            book.addPublishers(new Publisher("Dummy publisher"));
            bookService.createBook(book);

            var book1 = new Book("BP567#R", "Spring Microservices", "KCXEF12389", "Description1");
            book1.addAuthors(new Author("Maxwell", "Test description1"));
            book1.addCategories(new Category("New category"));
            book1.addPublishers(new Publisher("publisher2"));
            bookService.createBook(book1);

            var book2 = new Book("GH67F#", "Spring Boot", "UV#JH", "description2");
            book2.addAuthors(new Author("Josh Lang", "Test description2"));
            book2.addCategories(new Category("Spring category"));
            book2.addPublishers(new Publisher("publisher3"));
            bookService.createBook(book2);

            var user = new User("admin", passwordEncoder.encode("Temp123"), "admin@admin.in", List.of(new Role("ROLE_ADMIN")));
            userRepository.save(user);
        };
    }
}