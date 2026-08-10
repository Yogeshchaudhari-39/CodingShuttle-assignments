package com.codingshuttle.assignments.controller;

import com.codingshuttle.assignments.dto.AuthorDTO;
import com.codingshuttle.assignments.projections.BookProjection;
import com.codingshuttle.assignments.responce_dto.AuthorResponse;
import com.codingshuttle.assignments.service.AuthorService;

import com.codingshuttle.assignments.service.BookService;
import com.codingshuttle.assignments.utilClasess.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/v1/authors")
@RequiredArgsConstructor
public class AuthorController {

    public final AuthorService authorService;
    public final BookService bookService;


    @PostMapping("/author")
    public ResponseEntity<ApiResponse<?>> createAuthor(@RequestBody @Valid AuthorDTO author) {
        return new ResponseEntity<>(new ApiResponse<>(authorService.createAuthor(author)), HttpStatus.CREATED);
    }


    @GetMapping("/getauther")
    public ResponseEntity<ApiResponse<?>> getAuthor(@RequestParam Long authorId) {
        AuthorResponse authorById = authorService.findAuthorById(authorId);
        return new ResponseEntity<>(new ApiResponse<>(authorById), HttpStatus.FOUND);
    }


    @PostMapping("/updateauthor/{authorId}")
    public ResponseEntity<ApiResponse<?>> updateAuthor(@RequestBody @Valid Map<String, Object> author, @PathVariable Long authorId) {
        return new ResponseEntity<>(new ApiResponse<>(authorService.updateAuthorDetails(author, authorId)), HttpStatus.OK);
    }

    @DeleteMapping(value = "/delete-author/{authorId}")
    public ResponseEntity<ApiResponse<String>> deleteAuthor(@PathVariable Long authorId) {
        authorService.deleteAuthor(authorId);
        return new ResponseEntity<>(new ApiResponse<>("Author is successfully deleted"), HttpStatus.OK);
    }

    @GetMapping("/books_by_author/{authorId}/{pageNumber}")
    public ResponseEntity<ApiResponse<List<BookProjection>>> getBooksByAuthor(@PathVariable Long authorId, @PathVariable Integer pageNumber) {
        List<BookProjection> allBooksByAuthor = bookService.getAllBooksByAuthor(authorId, pageNumber);
        return new ResponseEntity<>(new ApiResponse<>(allBooksByAuthor),HttpStatus.FOUND);
    }

    @GetMapping(value = "/author/{pageNumber}")
    private ResponseEntity<ApiResponse<List<?>>> getAllAuthors(@PathVariable Integer pageNumber) {
         return new ResponseEntity<>(new ApiResponse<>(authorService.getAllAuthors(pageNumber)), HttpStatus.OK);
    }

    @GetMapping(value = "/author/{authorName}")
    public ResponseEntity<ApiResponse<?>> getAuthor(@PathVariable String authorName) {
       return new ResponseEntity<>(new ApiResponse<>(authorService.findAuthorByName(authorName)), HttpStatus.OK);
    }


}
