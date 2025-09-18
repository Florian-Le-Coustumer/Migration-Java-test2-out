package com.knf.dev.librarymanagementsystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class IndexController {
    
    @Autowired
    private SomeService someService;

    public IndexController(SomeService someService) {
        this.someService = someService;
    }

    @GetMapping("/somePath")
    public String handleGetRequest() {
        return "viewName";
    }

    @PostMapping("/somePath")
    public ModelObject handlePostRequest() {
        return modelObject;
    }

    @ExceptionHandler(Exception.class)
    public ErrorResponse handleException(Exception e) {
        return errorResponse;
    }

        @GetMapping("/login")
        public String login() {
            return "login";
        }
}