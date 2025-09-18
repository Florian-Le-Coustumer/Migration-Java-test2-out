package com.knf.dev.librarymanagementsystem.constant;

import java.util.Arrays;
import java.util.Optional;

enum Item {

    // Enum constants with associated name and fileName
    BOOK("all-book", "Book-List.csv"),
    CATEGORY("all-category", "Category-List.csv"),
    PUBLISHER("all-publisher", "Publisher-List.csv"),
    AUTHOR("all-author", "Author-List.csv");

    // Private final fields to hold the name and fileName
    private final String name;
    private final String fileName;

    // Constructor to initialize the fields
    Item(String name, String fileName) {
        this.name = name;
        this.fileName = fileName;
    }

    // Public method to get the name
    public String getName() {
        return name;
    }

    // Public method to get the fileName
    public String getFileName() {
        return fileName;
    }

    // Static method to find an Item by its name or fileName
    public static Optional<Item> getItemByValue(String value) {
        return Arrays.stream(Item.values())
            .filter(item -> item.name.equals(value) || item.fileName.equals(value))
            .findFirst();
    }
}