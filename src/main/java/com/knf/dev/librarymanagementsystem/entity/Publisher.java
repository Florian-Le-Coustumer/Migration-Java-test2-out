package com.knf.dev.librarymanagementsystem.entity;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

{
    @Entity
    @Table(name = "publishers")
    class Publisher {
        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long id;

        @Column(name = "name", length = 100, nullable = false, unique = true)
        private String name;

        @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE }, mappedBy = "publishers")
        private Set<Book> books = new HashSet<Book>();
    }

        public Publisher() {
            super();
        }

        public Publisher(String name) {
            this.name = name;
        }

    public Set<Book> getBooks() {
        return books;
    }

        public Long getId() {
            return id;
        }

    public String getName() {
        return name;
    }

    public void setBooks(Set<Book> booksParameter) {
        this.books = booksParameter;
    }

    public void setId(Long id) {
        this.id = id;
    }

        public void setName(String name) {
            this.name = name;
        }
}