package com.knf.dev.librarymanagementsystem.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.knf.dev.librarymanagementsystem.entity.Book;

package com.knf.dev.librarymanagementsystem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b WHERE b.name LIKE %?1% OR b.isbn LIKE %?1% OR b.serialName LIKE %?1%")
    List<Book> search(String keyword);
}