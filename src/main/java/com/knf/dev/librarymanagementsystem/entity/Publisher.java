package com.knf.dev.librarymanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Column;
import java.util.HashSet;
import java.util.Set;

package com.knf.dev.librarymanagementsystem;

import javax.persistence.*;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "publishers")
public class Publisher {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "name", length = 100, nullable = false, unique = true)
    private String name;

    @ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE }, mappedBy = "publishers")
    private Set<Book> books = new HashSet<Book>();

    package com.knf.dev.librarymanagementsystem;

    public class Publisher extends Superclass {
        
        public Publisher() {
            super();
        }
    }

    package com.knf.dev.librarymanagementsystem;

    public class Publisher {
        // Instance variable to store the name of the publisher
        private String name;

        // Constructor for the Publisher class
        public Publisher(String name) {
            // Assign the value of the parameter 'name' to the instance variable 'name'
            this.name = name;
        }
    }

        private Set<Book> books;

        public Agent() {
            books = new HashSet<>();
        }

        public Set<Book> getBooks() {
            return books;
        }

        private Long id;

        public SymbolInitAgent(Long idParameter) {
            this.id = idParameter;
        }

        public Long getId() {
            return id;
        }

        private String name;

        public Agent(String agentName) {
            this.name = agentName;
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