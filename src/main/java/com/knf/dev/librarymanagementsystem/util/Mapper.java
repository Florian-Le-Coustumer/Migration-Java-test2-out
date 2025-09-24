package com.knf.dev.librarymanagementsystem.util;

import java.util.List;
import java.util.stream.Collectors;
import com.knf.dev.librarymanagementsystem.entity.Author;
import com.knf.dev.librarymanagementsystem.entity.Book;
import com.knf.dev.librarymanagementsystem.entity.Category;
import com.knf.dev.librarymanagementsystem.entity.Publisher;
import com.knf.dev.librarymanagementsystem.vo.AuthorRecord;
import com.knf.dev.librarymanagementsystem.vo.BookRecord;
import com.knf.dev.librarymanagementsystem.vo.CategoryRecord;
import com.knf.dev.librarymanagementsystem.vo.PublisherRecord;

public class Mapper {

    public static List<AuthorRecord> authorModelToVo(List<Author> authors) {
        return authors.stream()
                      .map(author -> new AuthorRecord(author.getId(), author.getName(), author.getDescription()))
                      .toList();
    }

    public static List<BookRecord> bookModelToVo(List<Book> books) {
        return books.stream()
                    .map(book -> new BookRecord(
                            book.getId(),
                            book.getIsbn(),
                            book.getName(),
                            book.getSerialName(),
                            book.getDescription()
                    ))
                    .toList();
    }

    public static List<CategoryRecord> categoryModelToVo(List<Category> categories) {
        return categories.stream()
                         .map(category -> new CategoryRecord(
                                 category.getId(),
                                 category.getName()
                         ))
                         .toList();
    }

    public static List<PublisherRecord> publisherModelToVo(List<Publisher> publishers) {
        return publishers.stream()
                         .map(publisher -> new PublisherRecord(
                                 publisher.getId(),
                                 publisher.getName()
                         ))
                         .toList();
    }
}