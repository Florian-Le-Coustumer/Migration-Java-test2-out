package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class FileExportController {

    private final FileService fileService;

    public FileExportController(FileService fileService) {
        this.fileService = fileService;
    }

    public FileExportController(FileService fileService) {
        this.fileService = fileService;
    }

    @GetMapping("/export/{fileName}")
    public void exportCSV(@PathVariable String fileName, HttpServletResponse response) throws Exception {
        fileService.exportCSV(fileName, response);
    }
}