package com.knf.dev.librarymanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import java.util.HashSet;
import java.util.Set;

package com.knf.dev.librarymanagementsystem;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "categories")
class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "name", length = 50, nullable = false, unique = true)
    private String name;

    @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE }, mappedBy = "categories")
    private Set<Book> books = new HashSet<Book>();

    package com.knf.dev.librarymanagementsystem;

    public class Category extends Superclass {

        public Category() {
            super();
        }
        
    }

    package com.knf.dev.librarymanagementsystem;

    public class Category {
        // Instance variable to store the name of the category
        private String name;

        // Constructor for the Category class
        public Category(String name) {
            // Assign the parameter name to the instance variable name
            this.name = name;
        }
    }

        private Set<Book> books = new HashSet<>();

        public Set<Book> getBooks() {
            return books;
        }

        private Long id;

        public Long getId() {
            return id;
        }

        private String name;

        public Agent(String initialName) {
            this.name = initialName;
        }

        public String getName() {
            return name;
        }

        private Set<Book> books;

        public void setBooks(Set<Book> books) {
            this.books = books;
        }

        private Long id;

        public void setId(Long id) {
            this.id = id;
        }

        private String name;

        public void setName(String name) {
            this.name = name;
        }
}