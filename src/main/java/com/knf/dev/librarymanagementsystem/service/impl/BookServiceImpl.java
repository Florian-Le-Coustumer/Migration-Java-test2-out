package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import com.knf.dev.librarymanagementsystem.exception.NotFoundException;
import com.knf.dev.librarymanagementsystem.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

        public BookServiceImpl(BookRepository bookRepository) {
            this.bookRepository = bookRepository;
        }

    @Override
    public void createBook(Book book) {
        bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        var book = bookRepository.findById(id);
        if (book.isEmpty()) {
            throw new NotFoundException(String.format("Book not found with ID %d", id));
        }
        bookRepository.deleteById(book.get().getId());
    }

        @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
        public List<Book> findAllBooks() {
            return bookRepository.findAll();
        }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public Book findBookById(Long id) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        return optionalBook.orElseThrow(() -> 
            new NotFoundException(String.format("Book not found with ID %d", id))
        );
    }

    @Override
    public Page<Book> findPaginated(Pageable pageable) {
        long startTime = System.currentTimeMillis();

        List<Book> allBooks = findAllBooks();
        int pageSize = pageable.getPageSize();
        int currentPage = pageable.getPageNumber();
        int startItem = currentPage * pageSize;
        List<Book> list = new ArrayList<>();

        if (allBooks.size() < startItem) {
            list = Collections.emptyList();
        } else {
            int toIndex = Math.min(startItem + pageSize, allBooks.size());
            list = allBooks.subList(startItem, toIndex);
        }

        Page<Book> bookPage = new PageImpl<>(list, PageRequest.of(currentPage, pageSize), allBooks.size());

        long endTime = System.currentTimeMillis();
        System.out.println("Optimized method execution time: " + (endTime - startTime) + "ms");

        return bookPage;
    }

    @Transactional(readOnly = true, propagation = Propagation.SUPPORTS)
    public List<Book> searchBooks(String keyword) {
        if (keyword != null) {
            return bookRepository.search(keyword);
        }
        return bookRepository.findAll();
    }

    @Override
    public void updateBook(Book book) {
        bookRepository.save(book);
    }
}