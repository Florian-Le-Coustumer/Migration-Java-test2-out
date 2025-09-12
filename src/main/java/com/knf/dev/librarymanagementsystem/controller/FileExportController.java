package com.knf.dev.librarymanagementsystem.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

package com.knf.dev.librarymanagementsystem;

import org.springframework.stereotype.Controller;

@Controller
public class FileExportController {
    
    private final FileService fileService;

    public FileExportController(FileService fileService) {
        this.fileService = fileService;
    }

    package com.knf.dev.librarymanagementsystem;

    public class FileExportController {
        private final FileService fileService;

        public FileExportController(FileService fileServiceParameter) {
            this.fileService = fileServiceParameter;
        }
    }

    @GetMapping("/export/{fileName}")
    public void exportCSV(@PathVariable(value = "fileName") String fileName, HttpServletResponse response) throws Exception {
        fileService.exportCSV(fileName, response);
    }
}