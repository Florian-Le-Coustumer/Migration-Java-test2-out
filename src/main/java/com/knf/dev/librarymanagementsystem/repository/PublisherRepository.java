package com.knf.dev.librarymanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.List;
import java.util.stream.Collectors;

class Publisher {
    @Entity
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id; // Unique identifier for Publisher
    // Additional fields can be added here
}

interface PublisherRepository extends JpaRepository<Publisher, Long> {
}

@Service
class PublisherService {
    @Autowired
    PublisherRepository publisherRepository;
}

@RestController
class PublisherController {
    @Autowired
    PublisherService publisherService;
}