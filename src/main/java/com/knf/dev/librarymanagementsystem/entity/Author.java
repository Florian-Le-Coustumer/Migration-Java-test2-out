package com.knf.dev.librarymanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.GeneratedValue;
import java.util.HashSet;
import java.util.Set;

package com.knf.dev.librarymanagementsystem;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "authors")
class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "name", length = 100, nullable = false, unique = true)
    private String name;

    @Column(name = "description", length = 250, nullable = false)
    private String description;

    @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE }, mappedBy = "authors")
    private Set<Book> books = new HashSet<Book>();

    Long getId() {
        return id;
    }

    void setId(Long id) {
        this.id = id;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    String getDescription() {
        return description;
    }

    void setDescription(String description) {
        this.description = description;
    }

    Set<Book> getBooks() {
        return books;
    }

    void setBooks(Set<Book> books) {
        this.books = books;
    }

    package com.knf.dev.librarymanagementsystem;

    public class Author extends Superclass {
        
        public Author() {
            super();
        }
    }

    class Author {
        private String name;
        private String description;

        public Author(String name, String description) {
            this.name = name;
            this.description = description;
        }
    }

        private Set<Book> books;

        public Agent() {
            books = new HashSet<>();
        }

        public Set<Book> getBooks() {
            return books;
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

    private String name;

    public Agent(String inputName) {
        this.name = inputName;
    }

    public String getName() {
        return name;
    }

        private Set<Book> books;

        public void setBooks(Set<Book> books) {
            this.books = books;
        }

        private String description;

        public void setDescription(String descriptionParameter) {
            this.description = descriptionParameter;
        }

        private Long id;

        public void setId(Long id) {
            this.id = id;
        }

        // Private member variable to hold the name
        private String name;

        // Public method to set the name
        public void setName(String nameParameter) {
            // Assign the value of the parameter to the member variable
            this.name = nameParameter;
        }
}