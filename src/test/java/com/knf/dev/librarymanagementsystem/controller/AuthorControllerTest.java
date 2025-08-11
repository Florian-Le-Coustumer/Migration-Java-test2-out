package com.knf.dev.librarymanagementsystem.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.knf.dev.librarymanagementsystem.entity.Author;
import com.knf.dev.librarymanagementsystem.service.AuthorService;

public class AuthorControllerTest {

    @Mock
    private AuthorService authorService;

    @Mock
    private Model model;

    @Mock
    private BindingResult bindingResult;

    @InjectMocks
    private AuthorController authorController;

    private MockMvc mockMvc;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(authorController).build();
    }

    @Test
    public void testFindAllAuthors() throws Exception {
        Page<Author> page = new PageImpl<>(List.of(new Author()));
        when(authorService.findPaginated(any(PageRequest.class))).thenReturn(page);

        mockMvc.perform(get("/authors").param("page", "1").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(view().name("list-authors"))
                .andExpect(model().attributeExists("authors"))
                .andExpect(model().attributeExists("pageNumbers"));

        verify(authorService, times(1)).findPaginated(any(PageRequest.class));
    }

    @Test
    public void testFindAuthorById() throws Exception {
        Author author = new Author();
        when(authorService.findAuthorById(anyLong())).thenReturn(author);

        mockMvc.perform(get("/author/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("list-author"))
                .andExpect(model().attributeExists("author"));

        verify(authorService, times(1)).findAuthorById(anyLong());
    }

    @Test
    public void testShowCreateForm() throws Exception {
        mockMvc.perform(get("/addAuthor"))
                .andExpect(status().isOk())
                .andExpect(view().name("add-author"));
    }

    @Test
    public void testCreateAuthor() throws Exception {
        when(bindingResult.hasErrors()).thenReturn(false);

        mockMvc.perform(post("/add-author").flashAttr("author", new Author()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));

        verify(authorService, times(1)).createAuthor(any(Author.class));
    }

    @Test
    public void testShowUpdateForm() throws Exception {
        Author author = new Author();
        when(authorService.findAuthorById(anyLong())).thenReturn(author);

        mockMvc.perform(get("/updateAuthor/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("update-author"))
                .andExpect(model().attributeExists("author"));

        verify(authorService, times(1)).findAuthorById(anyLong());
    }

    @Test
    public void testUpdateAuthor() throws Exception {
        when(bindingResult.hasErrors()).thenReturn(false);

        mockMvc.perform(post("/update-author/1").flashAttr("author", new Author()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));

        verify(authorService, times(1)).updateAuthor(any(Author.class));
    }

    @Test
    public void testDeleteAuthor() throws Exception {
        mockMvc.perform(get("/remove-author/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));

        verify(authorService, times(1)).deleteAuthor(anyLong());
    }

    @Test
    public void testFindAllAuthors_EmptyPage() throws Exception {
        Page<Author> emptyPage = new PageImpl<>(Collections.emptyList());
        when(authorService.findPaginated(any(PageRequest.class))).thenReturn(emptyPage);

        mockMvc.perform(get("/authors").param("page", "1").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(view().name("list-authors"))
                .andExpect(model().attributeExists("authors"))
                .andExpect(model().attributeDoesNotExist("pageNumbers"));

        verify(authorService, times(1)).findPaginated(any(PageRequest.class));
    }

    @Test
    public void testFindAuthorById_NotFound() throws Exception {
        when(authorService.findAuthorById(anyLong())).thenReturn(null);

        mockMvc.perform(get("/author/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("list-author"))
                .andExpect(model().attributeDoesNotExist("author"));

        verify(authorService, times(1)).findAuthorById(anyLong());
    }

    @Test
    public void testCreateAuthor_WithErrors() throws Exception {
        when(bindingResult.hasErrors()).thenReturn(true);

        mockMvc.perform(post("/add-author").flashAttr("author", new Author()))
                .andExpect(status().isOk())
                .andExpect(view().name("add-author"));

        verify(authorService, times(0)).createAuthor(any(Author.class));
    }

    @Test
    public void testUpdateAuthor_WithErrors() throws Exception {
        when(bindingResult.hasErrors()).thenReturn(true);

        mockMvc.perform(post("/update-author/1").flashAttr("author", new Author()))
                .andExpect(status().isOk())
                .andExpect(view().name("update-author"));

        verify(authorService, times(0)).updateAuthor(any(Author.class));
    }

    @Test
    public void testDeleteAuthor_NotFound() throws Exception {
        doThrow(new IllegalArgumentException("Invalid author Id")).when(authorService).deleteAuthor(anyLong());

        mockMvc.perform(get("/remove-author/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));

        verify(authorService, times(1)).deleteAuthor(anyLong());
    }
}