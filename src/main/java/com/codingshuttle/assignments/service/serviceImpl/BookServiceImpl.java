package com.codingshuttle.assignments.service.serviceImpl;


import com.codingshuttle.assignments.custome_ecxeptions.ResourceNotFoundException;
import com.codingshuttle.assignments.dto.BookDTO;
import com.codingshuttle.assignments.entity.Author;
import com.codingshuttle.assignments.entity.Book;
import com.codingshuttle.assignments.entity.Library;
import com.codingshuttle.assignments.mapperInterfaces.BookMapper;
import com.codingshuttle.assignments.projections.BookProjection;
import com.codingshuttle.assignments.repository.AuthorRepository;
import com.codingshuttle.assignments.repository.BookRepository;
import com.codingshuttle.assignments.repository.LibraryRepository;
import com.codingshuttle.assignments.responce_dto.BookResponse;
import com.codingshuttle.assignments.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final LibraryRepository libraryRepository;

    private final BookMapper bookMapper;

    private final static Integer PAGE_SIZE = 5;

    @Override
    @Transactional
    public BookResponse addBook(BookDTO bookDTO, Long authorId, Long libraryId) {

        Author author = authorRepository.findById(authorId).orElseThrow(() -> new ResourceNotFoundException("Author not found"));
        Library library = libraryRepository.findById(libraryId).orElseThrow(() -> new ResourceNotFoundException("Library not found"));

        Book book = bookMapper.toBook(bookDTO);
        book.setAuthor(author);
        book.setLibrary(library);
        return bookMapper.toBookResponse(bookRepository.save(book));


    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse findById(Long bookId) {

        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + bookId));
        return bookMapper.toBookResponse(book);

    }

    @Transactional(readOnly = true)
    public List<BookProjection> getAllBooksByAuthor(Long authorId, Integer page) {
        if (!authorRepository.existsById(authorId)) {
            throw new ResourceNotFoundException("Author With id " + authorId + " Not found");
        }

        return bookRepository.findBooksByAuthorId(authorId, PageRequest.of(page, PAGE_SIZE)).getContent();


    }

    @Override
    @Transactional
    public BookResponse updateBook(Map<String, Object> bookDTO, Long bookId) {

        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + bookId));

        bookDTO.forEach((property, object) -> {

            Field field = ReflectionUtils.findField(Book.class, property);

            if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, book, object);

            }

        });
        return bookMapper.toBookResponse(bookRepository.save(book));
    }

    @Override
    @Transactional
    public void deleteBook(Long bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + bookId));
        bookRepository.delete(book);

    }

    @Override
    @Transactional
    public BookResponse findByTitle(String title) {
        Book book = (Book) bookRepository.findByTitleContaining(title).orElseThrow(() -> new ResourceNotFoundException("No Book Found With Title " + title));

        return bookMapper.toBookResponse(book);

    }

    @Override
    @Transactional
    public List<BookResponse> findAfterDate(LocalDate afterDate, Integer pageNumber) {
        Page<Book> byCreatedAtAfter = bookRepository.findByCreatedAtAfter(afterDate, PageRequest.of(pageNumber, PAGE_SIZE));
        if (byCreatedAtAfter.getTotalElements() == 0) {
            throw new ResourceNotFoundException("No Book Found With Created At " + afterDate);
        }
        return byCreatedAtAfter.getContent().stream().map(book -> bookMapper.toBookResponse(book)).collect(Collectors.toList());


    }


}
