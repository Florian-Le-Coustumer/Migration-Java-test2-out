package com.knf.dev.librarymanagementsystem.constant;

import java.util.Arrays;
import java.util.Optional;

package com.knf.dev.librarymanagementsystem;

import java.util.Optional;
import java.util.Arrays;

public enum Item {
    BOOK("all-book", "Book-List.csv"),
    CATEGORY("all-category", "Category-List.csv"),
    PUBLISHER("all-publisher", "Publisher-List.csv"),
    AUTHOR("all-author", "Author-List.csv");

    private final String name;
    private final String fileName;

    Item(String name, String fileName) {
        this.name = name;
        this.fileName = fileName;
    }

    public String getName() {
        return name;
    }

    public String getFileName() {
        return fileName;
    }

    public static Optional<Item> getItemByValue(String value) {
        return Arrays.stream(Item.values())
                .filter(item -> item.name.equals(value) || item.fileName.equals(value))
                .findFirst();
    }
}