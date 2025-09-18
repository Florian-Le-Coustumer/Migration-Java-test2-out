package com.knf.dev.librarymanagementsystem.entity;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

public class Category {

    private Long id;

    private String name;

    private Set<Book> books = new HashSet<>();

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "name", length = 50, nullable = false, unique = true)
    @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE }, mappedBy = "categories")

        public Category() {
            super();
        }

        public Category(String name) {
            this.name = name;
        }

    public Set<Book> getBooks() {
        return Set.copyOf(books);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setBooks(Set<Book> books) {
        this.books = books;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}