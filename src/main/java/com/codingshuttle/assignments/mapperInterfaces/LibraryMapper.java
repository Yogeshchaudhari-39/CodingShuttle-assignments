package com.codingshuttle.assignments.mapperInterfaces;

import com.codingshuttle.assignments.dto.LibraryDTO;
import com.codingshuttle.assignments.entity.Library;
import com.codingshuttle.assignments.responce_dto.LibraryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LibraryMapper {


    LibraryResponse toLibraryResponse(Library library);



    LibraryDTO toLibraryDTO(Library library);
    Library toLibrary(LibraryDTO libraryDTO);

}
