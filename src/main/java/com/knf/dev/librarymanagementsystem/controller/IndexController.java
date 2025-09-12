package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

package com.knf.dev.librarymanagementsystem;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.http.ResponseEntity;

@Controller
public class IndexController {

    private final ServiceType service;

    public IndexController(ServiceType service) {
        this.service = service;
    }

    @GetMapping("/path")
    public String handleGetRequest() {
        return "viewName"; // Replace with actual view name
    }

    @PostMapping("/path")
    public ModelAndView handlePostRequest() {
        return new ModelAndView("viewName"); // Replace with actual view name
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleError(Exception ex) {
        return ResponseEntity.status(500).body("Error occurred: " + ex.getMessage());
    }

        @GetMapping("/login")
        public String login() {
            return "login";
        }
}