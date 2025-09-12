package com.knf.dev.librarymanagementsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;
import java.util.Collection;

package com.knf.dev.librarymanagementsystem;

import jakarta.persistence.*;
import java.util.Collection;

@Entity
@Table(name = "user", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private String email;

    private String password;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(name = "users_roles", 
               joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"), 
               inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "id"))
    private Collection<Role> roles;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Collection<Role> getRoles() {
        return roles;
    }

    public void setRoles(Collection<Role> roles) {
        this.roles = roles;
    }

    package com.knf.dev.librarymanagementsystem;

    public class User {
        public User() {
            // Constructor with no parameters
            // No logic or initialization code
        }
    }

    package com.knf.dev.librarymanagementsystem;

    import java.util.Collection;

    public class User {

        // Instance Variables
        private String firstName;
        private String lastName;
        private String email;
        private String password;
        private Collection<Role> roles;

        // Constructor Method
        public User(String firstName, String lastName, String email, String password, Collection<Role> roles) {
            super(); // Initialize the superclass
            this.firstName = firstName; // Set the user's first name
            this.lastName = lastName; // Set the user's last name
            this.email = email; // Set the user's email address
            this.password = password; // Set the user's password
            this.roles = roles; // Set the user's roles collection
        }
    }

        private String email;

        public EmailClass(String emailInput) {
            this.email = emailInput;
        }

        public String getEmail() {
            return email;
        }

    private String firstName;

    public String getFirstName() {
        return firstName;
    }

        private Long id;

        public Long getId() {
            return id;
        }

    private String lastName;

    public MyClass(String lastNameInput) {
        this.lastName = lastNameInput;
    }

    public String getLastName() {
        return lastName;
    }

    class PasswordManager {
        private String password;

        public PasswordManager(String initialPassword) {
            this.password = initialPassword;
        }

        public String getPassword() {
            return password;
        }
    }

        private Collection<Role> roles;

        public Collection<Role> getRoles() {
            return roles;
        }

        private String email;

        public void setEmail(String emailParameter) {
            this.email = emailParameter;
        }

        private String firstName;

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        private Long id;

        public void setId(Long id) {
            this.id = id;
        }

        private String lastName;

        public void setLastName(String lastNameParameter) {
            this.lastName = lastNameParameter;
        }

        private String password;

        public void setPassword(String password) {
            this.password = password;
        }

        private Collection<Role> roles;

        public void setRoles(Collection<Role> roles) {
            this.roles = roles;
        }
}