package com.knf.dev.librarymanagementsystem.exception;

import java.io.Serializable;

public class NotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public NotFoundException(String message) {
        super(message);
    }
}