package com.knf.dev.librarymanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

package com.knf.dev.librarymanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class Application {

    private BCryptPasswordEncoder passwordEncoder;
    private BookService bookService;
    private UserRepository userRepository;

    @Autowired
    public void injectDependencies(BCryptPasswordEncoder passwordEncoder, BookService bookService, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.bookService = bookService;
        this.userRepository = userRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    METHOD initialCreate
        RETURN CommandLineRunner
            FUNCTION args -> 
                // Create first book instance
                DECLARE book AS Book WITH parameters ("AP1287", "Spring in Action", "CXEF12389", "Book description")
                CALL book.addAuthors WITH new Author("Matt", "dummy description")
                CALL book.addCategories WITH new Category("Dummy categary")
                CALL book.addPublishers WITH new Publisher("Dummy publisher")
                CALL bookService.createBook WITH book

                // Create second book instance
                DECLARE book1 AS Book WITH parameters ("BP567#R", "Spring Microservices", "KCXEF12389", "Description1")
                CALL book1.addAuthors WITH new Author("Maxwell", "Test description1")
                CALL book1.addCategories WITH new Category("New category")
                CALL book1.addPublishers WITH new Publisher("publisher2")
                CALL bookService.createBook WITH book1

                // Create third book instance
                DECLARE book2 AS Book WITH parameters ("GH67F#", "Spring Boot", "UV#JH", "description2")
                CALL book2.addAuthors WITH new Author("Josh Lang", "Test description2")
                CALL book2.addCategories WITH new Category("Spring category")
                CALL book2.addPublishers WITH new Publisher("publisher3")
                CALL bookService.createBook WITH book2

                // Create user instance
                DECLARE user AS User WITH parameters ("admin", "admin", "admin@admin.in", passwordEncoder.encode("Temp123"), 
                    Arrays.asList(new Role("ROLE_ADMIN")))
                CALL userRepository.save WITH user

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}