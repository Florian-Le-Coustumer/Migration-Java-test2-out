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

package com.knf.dev.librarymanagementsystem;

public class Mapper {
    // Attributes
    private Object sourceData;
    private Object mappedData;
    private Object configSettings;

    // Constructor
    public Mapper(Object sourceDataInput, Object configSettingsInput) {
        this.sourceData = sourceDataInput;
        this.configSettings = configSettingsInput;
        // Initialize mappedData to an empty state
        this.mappedData = new Object();
    }

    // Mapping Method
    public Object mapData(Object inputData) {
        // Validate input data
        if (!validateInputData(inputData)) {
            throw new RuntimeException("Invalid input data");
        }

        // Process input data according to mapping logic
        this.mappedData = processInputData(inputData, this.configSettings);

        // Return the mapped data
        return this.mappedData;
    }

    // Utility Method to validate input data
    private boolean validateInputData(Object inputData) {
        // Implement validation logic
        return true;
    }

    // Utility Method to configure mapping settings
    public void configureMappingSettings(Object newSettings) {
        this.configSettings = newSettings;
    }

    private Object processInputData(Object inputData, Object configSettings) {
        // Implement the mapping logic here
        return new Object(); // Placeholder for mapped data
    }

        List<AuthorRecord> authorModelToVo(List<Author> authors) {
            if (authors == null) {
                return List.of();
            }

            return authors.stream()
                    .map(author -> new AuthorRecord(
                            author.getId(),
                            author.getName(),
                            author.getDescription()))
                    .collect(Collectors.toList());
        }

    List<BookRecord> bookModelToVo(List<Book> books) {
        if (books == null) {
            return List.of();
        }

        return books.stream()
                .map(vo -> new BookRecord(vo.getId(), vo.getIsbn(), vo.getName(), vo.getSerialName(), vo.getDescription()))
                .collect(Collectors.toList());
    }

    List<CategoryRecord> categoryModelToVo(List<Category> categories) {
        if (categories == null) {
            return List.of();
        }

        return categories.stream()
                .filter(Objects::nonNull)
                .map(vo -> new CategoryRecord(vo.getId(), vo.getName()))
                .toList();
    }

    List<PublisherRecord> publisherModelToVo(List<Publisher> publishers) {
        return publishers.stream()
                .map(publisher -> new PublisherRecord(publisher.getId(), publisher.getName()))
                .collect(Collectors.toList());
    }
}