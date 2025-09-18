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
    private Object sourceData;
    private Object mappedData;
    private Object configSettings;

    public Mapper(Object sourceDataInput, Object configSettingsInput) {
        this.sourceData = sourceDataInput;
        this.configSettings = configSettingsInput;
        this.mappedData = new Object();
    }

    public Object mapData(Object inputData) {
        if (!validateInputData(inputData)) {
            throw new InvalidInputDataException();
        }
        try {
            this.mappedData = processInputData(inputData, configSettings);
        } catch (Exception e) {
            throw new MappingErrorException(e);
        }
        return mappedData;
    }

    private boolean validateInputData(Object inputData) {
        return true; // Implement validation logic
    }

    public void configureMappingSettings(Object newSettings) {
        this.configSettings = newSettings;
    }

    public List<AuthorRecord> authorModelToVo(List<Author> authors) {
        return authors.stream()
                .map(vo -> new AuthorRecord(vo.getId(), vo.getName(), vo.getDescription()))
                .collect(Collectors.toList());
    }

    public List<BookRecord> bookModelToVo(List<Book> books) {
        if (books == null) {
            return List.of();
        }

        return books.stream()
                .filter(Objects::nonNull)
                .map(book -> new BookRecord(
                        book.getId(),
                        book.getIsbn(),
                        book.getName(),
                        book.getSerialName(),
                        book.getDescription()))
                .collect(Collectors.toList());
    }

    public List<CategoryRecord> categoryModelToVo(List<Category> categories) {
        if (categories == null) {
            return List.of();
        }
        return categories.stream()
                .map(category -> new CategoryRecord(category.getId(), category.getName()))
                .collect(Collectors.toList());
    }

    public List<PublisherRecord> publisherModelToVo(List<Publisher> publishers) {
        if (publishers == null) {
            return List.of();
        }
        return publishers.stream()
                .map(publisher -> new PublisherRecord(publisher.getId(), publisher.getName()))
                .collect(Collectors.toList());
    }
}