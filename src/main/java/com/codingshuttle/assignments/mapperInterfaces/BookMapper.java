package com.codingshuttle.assignments.mapperInterfaces;


import com.codingshuttle.assignments.dto.BookDTO;
import com.codingshuttle.assignments.entity.Book;
import com.codingshuttle.assignments.responce_dto.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {


    @Mapping(target="libraryName",source ="library.libraryName" )
    @Mapping(target = "author" ,source = "author.name")
    BookResponse toBookResponse(Book book);
    BookDTO toBookDTO(Book book);


    Book toBook(BookDTO bookDTO);

}
