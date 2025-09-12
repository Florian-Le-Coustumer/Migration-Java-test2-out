package com.knf.dev.librarymanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashSet;
import java.util.Set;
import java.util.List;

package com.knf.dev.librarymanagementsystem;

import javax.persistence.*;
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

    public class Book extends Superclass {
        
        public Book() {
            super();
        }
    }

    class Book {
        private String isbn;
        private String name;
        private String serialName;
        private String description;

        public Book(String isbn, String name, String serialName, String description) {
            this.isbn = isbn;
            this.name = name;
            this.serialName = serialName;
            this.description = description;
        }
    }

        private Set<Book> books;

        public Author() {
            books = new HashSet<>();
        }

        public Set<Book> getBooks() {
            return books;
        }

        private Set<Author> authors;

        public Book() {
            authors = new HashSet<>();
        }

        public void addAuthors(Author author) {
            if (author != null) {
                authors.add(author);
                author.getBooks().add(this);
            }
        }

    public void addCategories(Category category) {
        if (category != null) {
            categories.add(category);
            var books = category.books;
            books.add(this);
        }
    }

    public void addPublishers(Publisher publisher) {
        // Add the provided publisher to the agent's list of publishers
        this.publishers.add(publisher);
        
        // Retrieve the list of agents (books) associated with the publisher
        var books = publisher.getBooks();
        
        // Add the current agent instance to the publisher's list of books
        books.add(this);
    }

        private Set<Author> authors = new HashSet<>();

        public AuthorManager() {
        }

        public Set<Author> getAuthors() {
            return authors;
        }

    private Set<Category> categories;

    public YourClassName() {
        categories = new HashSet<>();
    }

    public Set<Category> getCategories() {
        return categories;
    }

        private String description;

        public ClassName(String inputDescription) {
            this.description = inputDescription;
        }

        public String getDescription() {
            return description;
        }

    private Long id;

    public Long getId() {
        return id;
    }

        private String isbn;

        public String getIsbn() {
            return isbn;
        }

        // Private member variable to hold the agent's name
        private String name;

        // Constructor to initialize the name variable
        public Agent(String providedName) {
            name = providedName;
        }

        // Public method to get the name of the agent
        public String getName() {
            return name;
        }

    private Set<Publisher> publishers;

    public MyClass() {
        publishers = new HashSet<>();
    }

    public Set<Publisher> getPublishers() {
        return Set.copyOf(publishers);
    }

        private String serialName;

        public String getSerialName() {
            return serialName;
        }

        public void removeAuthors(Author author) {
            authors.remove(author);
            var books = author.getBooks();
            books.remove(this);
        }

        METHOD removeCategories(Category category)
            categories.remove(category)
            category.getBooks().remove(this)
        END METHOD

        METHOD removePublishers(Publisher publisher) {
            // Remove the specified Publisher from the collection of publishers
            this.publishers.remove(publisher);
            
            // Access the Publisher's collection of Book objects and remove the current instance
            publisher.getBooks().remove(this);
        }

        private Set<Author> authors;

        public void setAuthors(Set<Author> authors) {
            this.authors = authors;
        }

    private Set<Category> categories;

    public void setCategories(Set<Category> categories) {
        this.categories = categories;
    }

    private String description;

    public void setDescription(String descriptionParameter) {
        this.description = descriptionParameter;
    }

        private Long id;

        public void setId(Long id) {
            this.id = id;
        }

        private String isbn;

        public void setIsbn(String isbnParameter) {
            isbn = isbnParameter;
        }

        private String name;

        public void setName(String name) {
            this.name = name;
        }

    private Set<Publisher> publishers;

    public void setPublishers(Set<Publisher> publishers) {
        this.publishers = publishers;
    }

        private String serialName;

        public void setSerialName(String serialName) {
            this.serialName = serialName;
        }
}