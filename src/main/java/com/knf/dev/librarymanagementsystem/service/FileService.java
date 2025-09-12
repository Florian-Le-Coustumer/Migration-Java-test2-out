package com.knf.dev.librarymanagementsystem.service;

import java.io.IOException;
import jakarta.servlet.http.HttpServletResponse;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;

package com.knf.dev.librarymanagementsystem;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface FileService {

    void exportCSV(String fileName, HttpServletResponse response) 
            throws CsvDataTypeMismatchException, CsvRequiredFieldEmptyException, IOException;
}