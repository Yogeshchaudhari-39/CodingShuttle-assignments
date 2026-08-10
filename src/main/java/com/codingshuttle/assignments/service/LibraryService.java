package com.codingshuttle.assignments.service;


import com.codingshuttle.assignments.dto.LibraryDTO;
import com.codingshuttle.assignments.responce_dto.LibraryResponse;

import java.util.List;

public interface LibraryService {

    LibraryResponse createLibrary(LibraryDTO libraryDTO);

    void deleteLibrary(Long libraryId);

    LibraryResponse updateLibraryDetails(Long libraryId, LibraryDTO libraryDTO);


    LibraryResponse findById(Long libraryId);

    List<LibraryResponse> getAllLibraries(Integer pageNumber);
}
