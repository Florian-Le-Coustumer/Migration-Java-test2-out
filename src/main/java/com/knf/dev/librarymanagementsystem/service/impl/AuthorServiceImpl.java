package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import com.knf.dev.librarymanagementsystem.exception.EntityNotFoundException;
import com.knf.dev.librarymanagementsystem.exception.DataIntegrityViolationException;
import com.knf.dev.librarymanagementsystem.model.Author;
import com.knf.dev.librarymanagementsystem.repository.AuthorRepository;

@Service
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public void saveAuthor(Author author) {
        try {
            authorRepository.save(author);
        } catch (Exception e) {
            // Handle exception
        }
    }

    @Override
    public Author findAuthorById(Long id) {
        try {
            return authorRepository.findById(id).orElse(null);
        } catch (Exception e) {
            // Handle exception
            return null;
        }
    }

    @Override
    public void deleteAuthor(Long id) {
        try {
            authorRepository.deleteById(id);
        } catch (Exception e) {
            // Handle exception
        }
    }

        public AuthorServiceImpl(AuthorRepository authorRepository) {
            this.authorRepository = authorRepository;
        }

    @Override
    public void createAuthor(Author author) {
        authorRepository.save(author);
    }

    @Override
    public void deleteAuthor(Long id) {
        authorRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Author not found with ID " + id));
        authorRepository.deleteById(id);
    }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    @Override
    public List<Author> findAllAuthors() {
        return authorRepository.findAll();
    }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public Author findAuthorById(Long id) {
        return authorRepository.findById(id)
            .orElseThrow(() -> new NotFoundException(String.format("Author not found with ID %d", id)));
    }

    public Page<Author> findPaginated(Pageable pageable) {
        int pageSize = pageable.getPageSize();
        int currentPage = pageable.getPageNumber();
        int startItem = currentPage * pageSize;
        List<Author> list;

        List<Author> allAuthors = findAllAuthors();
        if (allAuthors.size() < startItem) {
            list = Collections.emptyList();
        } else {
            int toIndex = Math.min(startItem + pageSize, allAuthors.size());
            list = allAuthors.subList(startItem, toIndex);
        }

        return new PageImpl<>(list, PageRequest.of(currentPage, pageSize), allAuthors.size());
    }

    @Override
    public void updateAuthor(Author author) {
        authorRepository.save(author);
    }
}