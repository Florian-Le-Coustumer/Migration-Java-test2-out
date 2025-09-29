package com.knf.dev.librarymanagementsystem.service.impl;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import com.knf.dev.librarymanagementsystem.service.AuthorService;
import com.knf.dev.librarymanagementsystem.service.BookService;
import com.knf.dev.librarymanagementsystem.service.CategoryService;
import com.knf.dev.librarymanagementsystem.service.PublisherService;
import com.knf.dev.librarymanagementsystem.service.FileService;
import com.knf.dev.librarymanagementsystem.constant.Item;
import com.knf.dev.librarymanagementsystem.util.Mapper;
import com.knf.dev.librarymanagementsystem.vo.AuthorRecord;
import com.knf.dev.librarymanagementsystem.vo.BookRecord;
import com.knf.dev.librarymanagementsystem.vo.CategoryRecord;
import com.knf.dev.librarymanagementsystem.vo.PublisherRecord;
import com.opencsv.CSVWriter;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;

@Service
public class FileServiceImpl implements FileService {

    private final BookService bookService;
    private final AuthorService authorService;
    private final PublisherService publisherService;
    private final CategoryService categoryService;

    public FileServiceImpl(
        BookService bookService,
        AuthorService authorService,
        PublisherService publisherService,
        CategoryService categoryService
    ) {
        this.bookService = bookService;
        this.authorService = authorService;
        this.publisherService = publisherService;
        this.categoryService = categoryService;
    }

    public FileServiceImpl(BookService bookService, AuthorService authorService, PublisherService publisherService, CategoryService categoryService) {
        this.authorService = authorService;
        this.categoryService = categoryService;
        this.publisherService = publisherService;
        this.bookService = bookService;
    }

    @Override
    public void exportCSV(String fileName, HttpServletResponse response)
            throws CsvDataTypeMismatchException, CsvRequiredFieldEmptyException, IOException {
        var item = Item.getItemByValue(fileName);

        response.setContentType("text/csv");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + item.get().getFileName() + "\"");

        try (var writer = response.getWriter()) {
            switch (item.get()) {
                case BOOK -> {
                    var csvWriter = getWriter(writer);
                    var bookData = bookService.findAllBooks();
                    var mappedBookData = Mapper.bookModelToVo(bookData);
                    csvWriter.write(mappedBookData);
                }
                case AUTHOR -> {
                    var csvWriter = getWriter(writer);
                    var authorData = authorService.findAllAuthors();
                    var mappedAuthorData = Mapper.authorModelToVo(authorData);
                    csvWriter.write(mappedAuthorData);
                }
                case CATEGORY -> {
                    var csvWriter = getWriter(writer);
                    var categoryData = categoryService.findAllCategories();
                    var mappedCategoryData = Mapper.categoryModelToVo(categoryData);
                    csvWriter.write(mappedCategoryData);
                }
                case PUBLISHER -> {
                    var csvWriter = getWriter(writer);
                    var publisherData = publisherService.findAllPublishers();
                    var mappedPublisherData = Mapper.publisherModelToVo(publisherData);
                    csvWriter.write(mappedPublisherData);
                }
            }
        }
    }

    private static <T> StatefulBeanToCsv<T> getWriter(PrintWriter printWriter) {
        return new StatefulBeanToCsvBuilder<T>(printWriter)
                .withQuotechar(CSVWriter.NO_QUOTE_CHARACTER)
                .withSeparator(CSVWriter.DEFAULT_SEPARATOR)
                .withOrderedResults(false)
                .build();
    }
}