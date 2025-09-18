package com.knf.dev.librarymanagementsystem.service.impl;

import com.knf.dev.librarymanagementsystem.service.BookService;
import com.knf.dev.librarymanagementsystem.service.AuthorService;
import com.knf.dev.librarymanagementsystem.service.PublisherService;
import com.knf.dev.librarymanagementsystem.service.CategoryService;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.PrintWriter;
import java.util.List;

@Service
public class FileServiceImpl implements FileService {

    private final BookService bookService;
    private final AuthorService authorService;
    private final PublisherService publisherService;
    private final CategoryService categoryService;

    public FileServiceImpl(BookService bookService, AuthorService authorService, PublisherService publisherService, CategoryService categoryService) {
        this.bookService = bookService;
        this.authorService = authorService;
        this.publisherService = publisherService;
        this.categoryService = categoryService;
    }

    public void method1() {
        // Logic for method1
        // Include error handling
        // Include logging
    }

    public void method2() {
        // Logic for method2
        // Include error handling
        // Include logging
    }

    // Additional methods as defined in FileService interface
    // Each method should include error handling and logging

        public FileServiceImpl(BookService bookService, AuthorService authorService, PublisherService publisherService, CategoryService categoryService) {
            this.authorService = authorService;
            this.categoryService = categoryService;
            this.publisherService = publisherService;
            this.bookService = bookService;
        }

    public void exportCSV(String fileName, HttpServletResponse response) 
            throws CsvDataTypeMismatchException, CsvRequiredFieldEmptyException, IOException {
        
        Item item = Item.getItemByValue(fileName);
        
        response.setContentType("text/csv");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + item.get().getFileName() + "\"");
        
        switch (item.get()) {
            case BOOK:
                StatefulBeanToCsv<BookVo> writer1 = getWriter(response.getWriter());
                writer1.write(Mapper.bookModelToVo(bookService.findAllBooks()));
                break;
            case AUTHOR:
                StatefulBeanToCsv<AuthorVo> writer2 = getWriter(response.getWriter());
                writer2.write(Mapper.authorModelToVo(authorService.findAllAuthors()));
                break;
            case CATEGORY:
                StatefulBeanToCsv<CategoryVo> writer3 = getWriter(response.getWriter());
                writer3.write(Mapper.categoryModelToVo(categoryService.findAllCategories()));
                break;
            case PUBLISHER:
                StatefulBeanToCsv<PublisherVo> writer4 = getWriter(response.getWriter());
                writer4.write(Mapper.publisherModelToVo(publisherService.findAllPublishers()));
                break;
        }
    }

    private static <T> StatefulBeanToCsv<T> getWriter(PrintWriter printWriter) {
        StatefulBeanToCsvBuilder<T> builder = new StatefulBeanToCsvBuilder<>(printWriter);
        builder.setQuotechar(CSVWriter.NO_QUOTE_CHARACTER);
        builder.setSeparator(CSVWriter.DEFAULT_SEPARATOR);
        builder.setOrderedResults(false);
        return builder.build();
    }
}