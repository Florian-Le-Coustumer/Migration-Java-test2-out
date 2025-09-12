package com.knf.dev.librarymanagementsystem.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import java.io.PrintWriter;
import java.util.List;
import com.knf.dev.librarymanagementsystem.service.BookService;
import com.knf.dev.librarymanagementsystem.service.AuthorService;
import com.knf.dev.librarymanagementsystem.service.PublisherService;
import com.knf.dev.librarymanagementsystem.service.CategoryService;
import com.knf.dev.librarymanagementsystem.model.Item;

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

    public returnType methodName(parameters) {
        // Implement method logic
        // Handle exceptions that may arise
        try {
            // Core logic of the method
        } catch (Exception e) {
            // Handle exception appropriately
            // Log the error
        }

        // Log method execution details
    }

    // Additional methods as required by FileService interface
    // Each method should follow the same structure for error handling and logging

    package com.knf.dev.librarymanagementsystem;

    public class FileServiceImpl {

        private BookService bookService;
        private AuthorService authorService;
        private PublisherService publisherService;
        private CategoryService categoryService;

        public FileServiceImpl(BookService bookService, AuthorService authorService, PublisherService publisherService, CategoryService categoryService) {
            this.bookService = bookService;
            this.authorService = authorService;
            this.publisherService = publisherService;
            this.categoryService = categoryService;
        }
    }

        public void exportCSV(String fileName, HttpServletResponse response) 
                throws CsvDataTypeMismatchException, CsvRequiredFieldEmptyException, IOException {
            
            // Retrieve the Item based on the fileName
            Item item = Item.getItemByValue(fileName);
            
            // Set the response content type to CSV
            response.setContentType("text/csv");
            
            // Set the Content-Disposition header for the response
            response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + item.getFileName() + "\"");
            
            // Switch based on the type of the retrieved Item
            switch (item.getType()) {
                case BOOK:
                    try (StatefulBeanToCsv<BookVO> writer = getWriter(response.getWriter())) {
                        List<Book> data = bookService.findAllBooks();
                        List<BookVO> voData = Mapper.bookModelToVo(data);
                        writer.write(voData);
                    }
                    break;

                case AUTHOR:
                    try (StatefulBeanToCsv<AuthorVO> writer = getWriter(response.getWriter())) {
                        List<Author> data = authorService.findAllAuthors();
                        List<AuthorVO> voData = Mapper.authorModelToVo(data);
                        writer.write(voData);
                    }
                    break;

                case CATEGORY:
                    try (StatefulBeanToCsv<CategoryVO> writer = getWriter(response.getWriter())) {
                        List<Category> data = categoryService.findAllCategories();
                        List<CategoryVO> voData = Mapper.categoryModelToVo(data);
                        writer.write(voData);
                    }
                    break;

                case PUBLISHER:
                    try (StatefulBeanToCsv<PublisherVO> writer = getWriter(response.getWriter())) {
                        List<Publisher> data = publisherService.findAllPublishers();
                        List<PublisherVO> voData = Mapper.publisherModelToVo(data);
                        writer.write(voData);
                    }
                    break;
            }
        }

    private static <T> StatefulBeanToCsv<T> getWriter(PrintWriter printWriter) {
        var builder = new StatefulBeanToCsvBuilder<T>(printWriter);
        builder.setQuotechar(CSVWriter.NO_QUOTE_CHARACTER);
        builder.setSeparator(CSVWriter.DEFAULT_SEPARATOR);
        builder.setOrderedResults(false);
        return builder.build();
    }
}