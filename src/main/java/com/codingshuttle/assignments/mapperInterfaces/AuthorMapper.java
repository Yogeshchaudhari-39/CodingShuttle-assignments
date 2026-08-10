package com.codingshuttle.assignments.mapperInterfaces;


import com.codingshuttle.assignments.dto.AuthorDTO;
import com.codingshuttle.assignments.entity.Author;
import com.codingshuttle.assignments.responce_dto.AuthorResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper {


    AuthorResponse toAuthorResponse(Author author);
    AuthorDTO authorToAuthorDTO(Author author);

    Author authorDTOToAuthor(AuthorDTO authorDTO);

}
