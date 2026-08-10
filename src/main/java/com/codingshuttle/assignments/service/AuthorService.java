package com.codingshuttle.assignments.service;

import com.codingshuttle.assignments.dto.AuthorDTO;
import com.codingshuttle.assignments.responce_dto.AuthorResponse;

import java.util.List;
import java.util.Map;

public interface AuthorService {
   AuthorResponse createAuthor(AuthorDTO author);

   AuthorResponse findAuthorById(Long authorId);

   AuthorResponse updateAuthorDetails( Map<String, Object> author, Long authorId);

   void deleteAuthor(Long authorId);

   List<AuthorResponse> getAllAuthors( Integer pageNumber);

   AuthorResponse findAuthorByName(String authorName);
}
