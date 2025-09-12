package com.knf.dev.librarymanagementsystem.service;

package com.knf.dev.librarymanagementsystem;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToMany;

package com.knf.dev.librarymanagementsystem;

import java.util.List;

public interface BookService {

    /**
     * Retrieve a list of all Book objects.
     * 
     * @return List of all books
     */
    List<Book> findAllBooks();

    /**
     * Accept a search keyword and return a list of Book objects that match the keyword.
     * 
     * @param keyword the search keyword
     * @return List of matching books
     */
    List<Book> searchBooks(String keyword);

    /**
     * Accept a book ID and return the corresponding Book object.
     * 
     * @param id the ID of the book
     * @return the Book object
     */
    Book findBookById(Long id);

    /**
     * Accept a Book object and create a new book entry.
     * 
     * @param book the Book object to create
     */
    void createBook(Book book);

    /**
     * Accept a Book object and update the existing book entry.
     * 
     * @param book the Book object to update
     */
    void updateBook(Book book);

    /**
     * Accept a book ID and delete the corresponding book entry.
     * 
     * @param id the ID of the book to delete
     */
    void deleteBook(Long id);

    /**
     * Accept a Pageable object and return a paginated list of Book objects.
     * 
     * @param pageable the pagination information
     * @return a paginated list of books
     */
    Page<Book> findPaginated(Pageable pageable);
}