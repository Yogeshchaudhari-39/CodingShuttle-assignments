package com.codingshuttle.assignments.controller;

import com.codingshuttle.assignments.dto.BookDTO;
import com.codingshuttle.assignments.responce_dto.BookResponse;
import com.codingshuttle.assignments.service.BookService;
import com.codingshuttle.assignments.utilClasess.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping(value = "/book")
    public ResponseEntity<ApiResponse<?>> createBook(@RequestBody @Valid BookDTO bookDTO, @RequestParam Long authorId, @RequestParam Long libraryId) {
        return new ResponseEntity<>(new ApiResponse<>(bookService.addBook(bookDTO,authorId,libraryId)), HttpStatus.CREATED);
    }

    @GetMapping(value = "/book")
    public ResponseEntity<ApiResponse<?>> getBook(@RequestParam Long bookId) {
       return new ResponseEntity<>(new ApiResponse<>(bookService.findById(bookId)), HttpStatus.FOUND);
    }

    @PutMapping(value = "/book/{bookId}")
    public ResponseEntity<ApiResponse<?>> updateBook(@RequestBody @Valid Map<String,Object> bookDTO, @PathVariable Long bookId) {
        return new ResponseEntity<>(new ApiResponse<>(bookService.updateBook(bookDTO,bookId)), HttpStatus.OK);
    }

    @DeleteMapping(value = "/book")
    public ResponseEntity<ApiResponse<String>> deleteBook(@RequestParam Long bookId) {
        bookService.deleteBook(bookId);
        return new ResponseEntity<>(new ApiResponse<>("Book Deleted Successfully"),HttpStatus.OK);
    }

    @GetMapping(value = "/{title}")
    public ResponseEntity<ApiResponse<?>> getBookByTitle(@PathVariable String title) {
        return new ResponseEntity<>(new ApiResponse<>(bookService.findByTitle(title)), HttpStatus.FOUND);
    }

    @GetMapping(value = "/after-date/{date}/{pageNumber}")
    public ResponseEntity<ApiResponse<List<?>>> getBookAfterDate(@PathVariable LocalDate date,@PathVariable Integer pageNumber) {
        List<BookResponse> afterDate = bookService.findAfterDate(date, pageNumber);
        return new ResponseEntity<>(new ApiResponse<>(afterDate),HttpStatus.FOUND);
    }

}
