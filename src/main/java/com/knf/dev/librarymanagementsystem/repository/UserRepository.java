package com.knf.dev.librarymanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.knf.dev.librarymanagementsystem.entity.User;

class User {
    @Id
    private Long id;
    private String email;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}

class Application {
    @SpringBootApplication
    public static void main(String[] args) {
    }
}