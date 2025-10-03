package com.knf.dev.librarymanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.data.jpa.repository.JpaRepository;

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
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Optional;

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

    public static List<PublisherRecord> publisherModelToVo(List<Publisher> publishers) {
        return publishers.stream()
                .map(publisher -> new PublisherRecord(
                        publisher.getId(),
                        publisher.getName()))
                .toList();
    }

    public static List<PublisherRecord> publisherModelToVo(List<Publisher> publishers) {
        return publishers.stream()
                .map(publisher -> new PublisherRecord(
                        publisher.getId(),
                        publisher.getName()))
                .toList();
    }
}