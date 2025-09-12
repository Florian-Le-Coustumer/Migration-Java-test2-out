package com.knf.dev.librarymanagementsystem.exception;

import java.io.Serializable;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;

package com.knf.dev.librarymanagementsystem;

public class NotFoundException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;

    public class NotFoundException extends Exception {

        public NotFoundException(String message) {
            super(message);
        }
    }
}