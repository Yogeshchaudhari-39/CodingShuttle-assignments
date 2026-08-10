package com.codingshuttle.assignments.service;

import com.codingshuttle.assignments.dto.BookDTO;
import com.codingshuttle.assignments.projections.BookProjection;
import com.codingshuttle.assignments.responce_dto.BookResponse;

import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface BookService {
    BookResponse addBook(BookDTO bookDTO, Long authorId, Long libraryId);

    BookResponse findById(Long bookId);

    BookResponse updateBook( Map<String, Object> bookDTO, Long bookId);

    void deleteBook(Long bookId);

    BookResponse findByTitle(String title);



    List<BookResponse> findAfterDate(LocalDate afterDate,Integer pageNumber);

    List<BookProjection> getAllBooksByAuthor(Long authorId, Integer pageNumber);
}
