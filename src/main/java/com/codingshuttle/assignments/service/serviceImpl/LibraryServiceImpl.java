package com.codingshuttle.assignments.service.serviceImpl;

import com.codingshuttle.assignments.custome_ecxeptions.ResourceNotFoundException;
import com.codingshuttle.assignments.dto.LibraryDTO;
import com.codingshuttle.assignments.entity.Library;
import com.codingshuttle.assignments.mapperInterfaces.LibraryMapper;
import com.codingshuttle.assignments.repository.LibraryRepository;
import com.codingshuttle.assignments.responce_dto.LibraryResponse;
import com.codingshuttle.assignments.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LibraryServiceImpl implements LibraryService {

    private final LibraryRepository libraryRepository;

    private final LibraryMapper libraryMapper;

    private final static int PAGE_SIZE=5;

    @Override
    @Transactional
    public LibraryResponse createLibrary(LibraryDTO libraryDTO) {

        Library library = libraryMapper.toLibrary(libraryDTO);
        return libraryMapper.toLibraryResponse(libraryRepository.save(library));

    }

    @Override
    @Transactional
    public void deleteLibrary(Long libraryId) {

        Library library = libraryRepository.findById(libraryId).orElseThrow(() -> new ResourceNotFoundException("Library with id" + libraryId + "Not Found"));

        libraryRepository.delete(library);
    }

    @Transactional
    @Override
    public LibraryResponse updateLibraryDetails(Long libraryId, LibraryDTO libraryDTO) {

        Library library = libraryRepository.findById(libraryId).orElseThrow(() -> new ResourceNotFoundException("Library with id" + libraryId + "Not Found"));

        Library library1 = libraryMapper.toLibrary(libraryDTO);
        library.setLibraryName(libraryDTO.libraryName());
        library.setLocation(libraryDTO.location());

        return libraryMapper.toLibraryResponse(library);
    }

    @Override
    @Transactional(readOnly = true)
    public LibraryResponse findById(Long libraryId) {

        Library library = libraryRepository.findById(libraryId).orElseThrow(() -> new ResourceNotFoundException("Library with id" + libraryId + "Not Found"));


        return libraryMapper.toLibraryResponse(library);

    }

    @Override
    @Transactional(readOnly = true)
    public List<LibraryResponse> getAllLibraries(Integer pageNumber) {
        List<Library> all = libraryRepository.findAll(PageRequest.of(pageNumber, PAGE_SIZE)).getContent();
       return all.stream().map(library -> libraryMapper.toLibraryResponse(library)).collect(Collectors.toList());

    }
}
