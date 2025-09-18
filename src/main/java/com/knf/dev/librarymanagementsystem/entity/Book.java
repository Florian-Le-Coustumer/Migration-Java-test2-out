package com.knf.dev.librarymanagementsystem.entity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

{
    @Entity
    @Table(name = "books")
    public class Book {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long id;

        @Column(name = "isbn", length = 50, nullable = false, unique = true)
        private String isbn;

        @Column(name = "name", length = 100, nullable = false)
        private String name;

        @Column(name = "serialName", length = 50, nullable = false)
        private String serialName;

        @Column(name = "description", length = 250, nullable = false)
        private String description;

        @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE })
        @JoinTable(name = "books_authors", joinColumns = { @JoinColumn(name = "book_id") }, inverseJoinColumns = { @JoinColumn(name = "author_id") })
        private Set<Author> authors = new HashSet<>();

        @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
        @JoinTable(name = "books_categories", joinColumns = { @JoinColumn(name = "book_id") }, inverseJoinColumns = { @JoinColumn(name = "category_id") })
        private Set<Category> categories = new HashSet<>();

        @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
        @JoinTable(name = "books_publishers", joinColumns = { @JoinColumn(name = "book_id") }, inverseJoinColumns = { @JoinColumn(name = "publisher_id") })
        private Set<Publisher> publishers = new HashSet<>();

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getIsbn() {
            return isbn;
        }

        public void setIsbn(String isbn) {
            this.isbn = isbn;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSerialName() {
            return serialName;
        }

        public void setSerialName(String serialName) {
            this.serialName = serialName;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public Set<Author> getAuthors() {
            return authors;
        }

        public void setAuthors(Set<Author> authors) {
            this.authors = authors;
        }

        public Set<Category> getCategories() {
            return categories;
        }

        public void setCategories(Set<Category> categories) {
            this.categories = categories;
        }

        public Set<Publisher> getPublishers() {
            return publishers;
        }

        public void setPublishers(Set<Publisher> publishers) {
            this.publishers = publishers;
        }

        public Book() {
        }

        @Override
        public String toString() {
            return "Book{" +
                    "id=" + id +
                    ", isbn='" + isbn + '\'' +
                    ", name='" + name + '\'' +
                    ", serialName='" + serialName + '\'' +
                    ", description='" + description + '\'' +
                    '}';
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Book)) return false;
            Book book = (Book) obj;
            return id != null && id.equals(book.id);
        }

        @Override
        public int hashCode() {
            return 31;
        }
    }

        public Book() {
            super();
        }

        public Book(String isbn, String name, String serialName, String description) {
            this.isbn = isbn;
            this.name = name;
            this.serialName = serialName;
            this.description = description;
        }

    public void addAuthors(Author author) {
        if (author != null) {
            authors.add(author);
            author.getBooks().add(this);
        }
    }

    public void addCategories(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        if (!categories.contains(category)) {
            categories.add(category);
            category.getBooks().add(this);
        }
    }

    public void addPublishers(Publisher publisher) {
        publishers.add(publisher);
        var books = publisher.getBooks();
        books.add(this);
    }

    public Set<Author> getAuthors() {
        return authors;
    }

    public Set<Category> getCategories() {
        return categories;
    }

    public String getDescription() {
        return description;
    }

        public Long getId() {
            return id;
        }

        public String getIsbn() {
            return isbn;
        }

    public String getName() {
        return name;
    }

    public Set<Publisher> getPublishers() {
        return Set.copyOf(publishers);
    }

    public String getSerialName() {
        return serialName;
    }

    public void removeAuthors(Author author) {
        this.authors.remove(author);
        var books = author.getBooks();
        if (books != null) {
            books.remove(this);
        }
    }

    public void removeCategories(Category category) {
        categories.remove(category);
        category.getBooks().remove(this);
    }

    public void removePublishers(Publisher publisher) {
        this.publishers.remove(publisher);
        publisher.getBooks().forEach(book -> book.removePublisher(this));
    }

    public void setAuthors(Set<Author> authors) {
        this.authors = authors;
    }

    public void setCategories(Set<Category> categories) {
        this.categories = categories;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

        public void setName(String name) {
            this.name = name;
        }

    public void setPublishers(Set<Publisher> publishers) {
        this.publishers = publishers;
    }

    public void setSerialName(String serialName) {
        this.serialName = serialName;
    }
}