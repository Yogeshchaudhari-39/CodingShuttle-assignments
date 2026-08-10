package com.codingshuttle.assignments.service.serviceImpl;


import com.codingshuttle.assignments.custome_ecxeptions.ResourceNotFoundException;
import com.codingshuttle.assignments.dto.AuthorDTO;
import com.codingshuttle.assignments.entity.Author;
import com.codingshuttle.assignments.mapperInterfaces.AuthorMapper;
import com.codingshuttle.assignments.mapperInterfaces.BookMapper;
import com.codingshuttle.assignments.repository.AuthorRepository;
import com.codingshuttle.assignments.repository.BookRepository;
import com.codingshuttle.assignments.responce_dto.AuthorResponse;
import com.codingshuttle.assignments.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    private final AuthorMapper authorMapper;

    private final BookMapper bookMapper;

    private final BookRepository bookRepository;

    private final static Integer PAGE_SIZE = 5;

    @Override
    @Transactional


    public AuthorResponse createAuthor(AuthorDTO authorDTO) {

        Author authorToBeSaved = authorMapper.authorDTOToAuthor(authorDTO);
        Author author = authorRepository.save(authorToBeSaved);
        return authorMapper.toAuthorResponse(author);

    }

    @Override
    @Transactional(readOnly = true)
    public AuthorResponse findAuthorById(Long authorId) {

        Author author = authorRepository.findById(authorId).orElseThrow(() -> new ResourceNotFoundException("Author With id " + authorId + " Not found"));

        return authorMapper.toAuthorResponse(author);


    }

    @Override
    @Transactional
    public AuthorResponse updateAuthorDetails(Map<String, Object> author, Long authorId) {

        Author authorToBeUpdate = authorRepository.findById(authorId).orElseThrow(() -> new ResourceNotFoundException("Author With id " + authorId + " Not found"));

        author.forEach((property, object) -> {

            Field field = ReflectionUtils.findField(Author.class, property);
            if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, authorToBeUpdate, object);

            }
        });
        authorRepository.save(authorToBeUpdate);
        return authorMapper.toAuthorResponse(authorToBeUpdate);
    }

    @Override
    @Transactional
    public void deleteAuthor(Long authorId) {
        authorRepository.findById(authorId).orElseThrow(() -> new ResourceNotFoundException("Author With id " + authorId + " Not found"));
        authorRepository.deleteById(authorId);
        return;
    }




    @Override
    @Transactional(readOnly = true)
    public List<AuthorResponse> getAllAuthors(Integer pageNumber) {

        List<Author> content = authorRepository.findAll(PageRequest.of(pageNumber, PAGE_SIZE)).getContent();
        if (content == null || content.isEmpty()) {
            throw new ResourceNotFoundException("Authors Not Found ");
        }

        return content.stream().map(author -> authorMapper.toAuthorResponse(author)).collect(Collectors.toList());

    }

    @Override
    @Transactional(readOnly = true)
    public AuthorResponse findAuthorByName(String authorName) {
        Author author = authorRepository.findByNameContaining(authorName).orElseThrow(() -> new ResourceNotFoundException("Author With name " + authorName + " Not found"));
        return authorMapper.toAuthorResponse(author);

    }
}
