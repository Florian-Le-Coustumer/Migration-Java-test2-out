package com.knf.dev.librarymanagementsystem.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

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

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
    @JoinTable(
        name = "books_authors",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private Set<Author> authors = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "books_categories",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "books_publishers",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "publisher_id")
    )
    private Set<Publisher> publishers = new HashSet<>();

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
        if (author == null) {
            return;
        }
        this.authors.add(author);
        author.getBooks().add(this);
    }

    public void addCategories(Category category) {
        if (category == null) {
            return;
        }
        this.categories.add(category);
        category.getBooks().add(this);
    }

    public void addPublishers(Publisher publisher) {
        if (publisher == null) {
            return;
        }
        this.publishers.add(publisher);
        publisher.getBooks().add(this);
    }

    public Set<Author> getAuthors() {
        return authors;
    }

    public Set<Category> getCategories() {
        return Set.copyOf(categories);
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
        return publishers;
    }

    public String getSerialName() {
        return serialName;
    }

    public void removeAuthors(Author author) {
        authors.remove(author);
        author.getBooks().remove(this);
    }

    public void removeCategories(Category category) {
        categories.remove(category);
        category.getBooks().remove(this);
    }

    public void removePublishers(Publisher publisher) {
        publishers.remove(publisher);
        if (publisher != null && publisher.getBooks() != null) {
            publisher.getBooks().remove(this);
        }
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