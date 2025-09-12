package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;
import com.knf.dev.librarymanagementsystem.exception.EntityNotFoundException;
import com.knf.dev.librarymanagementsystem.exception.DataIntegrityViolationException;
import com.knf.dev.librarymanagementsystem.model.Author;
import com.knf.dev.librarymanagementsystem.repository.AuthorRepository;

package com.knf.dev.librarymanagementsystem;

import org.springframework.stereotype.Service;

@Service
public class AuthorServiceImpl implements AuthorService {
    
    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }
} 

public interface AuthorService {
    
    void createAuthor(Author author);
    
    Author getAuthorById(Long id);
    
    void updateAuthor(Author author);
    
    void deleteAuthor(Long id);
}

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "authors")
public class Author {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    
    // Other relevant attributes

    package com.knf.dev.librarymanagementsystem;

    public class AuthorServiceImpl {
        private final AuthorRepository authorRepository;

        public AuthorServiceImpl(AuthorRepository authorRepositoryParameter) {
            this.authorRepository = authorRepositoryParameter;
        }
    }

        @Override
        public void createAuthor(Author author) {
            authorRepository.save(author);
        }

        public interface AuthorRepository {
            void save(Author author);
        }

        public class Author {
            private String name;
            private String email;

            // Getters and Setters
        }

        void deleteAuthor(Long id) {
            authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String.format("Author not found with ID %d", id)));
            authorRepository.deleteById(id);
        }

        @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
        @Override
        public List<Author> findAllAuthors() {
            return authorRepository.findAll();
        }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public Author findAuthorById(Long id) {
        var authorOptional = authorRepository.findById(id);
        return authorOptional.orElseThrow(() -> new NotFoundException(String.format("Author not found with ID %d", id)));
    }

        Page<Author> findPaginated(Pageable pageable) {
            int pageSize = pageable.getPageSize();
            int currentPage = pageable.getPageNumber();
            int startItem = currentPage * pageSize;
            List<Author> list;

            List<Author> authors = findAllAuthors();
            if (authors.size() < startItem) {
                list = Collections.emptyList();
            } else {
                int toIndex = Math.min(startItem + pageSize, authors.size());
                list = authors.subList(startItem, toIndex);
            }

            return new PageImpl<>(list, PageRequest.of(currentPage, pageSize), authors.size());
        }

    @Override
    public void updateAuthor(Author author) {
        authorRepository.save(author);
    }
}