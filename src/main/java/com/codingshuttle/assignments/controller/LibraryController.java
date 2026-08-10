package com.codingshuttle.assignments.controller;

import com.codingshuttle.assignments.dto.LibraryDTO;
import com.codingshuttle.assignments.responce_dto.LibraryResponse;
import com.codingshuttle.assignments.service.LibraryService;
import com.codingshuttle.assignments.utilClasess.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/v1/libraries")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService libraryService;


    @PostMapping(value = "/create")
    public ResponseEntity<ApiResponse<?>> createLibrary(@RequestBody @Valid LibraryDTO libraryDTO) {
       LibraryResponse libraryResponse= libraryService.createLibrary(libraryDTO);
        return new ResponseEntity<>(new ApiResponse<>(libraryResponse), HttpStatus.CREATED);
    }

    @DeleteMapping(value = "/{libraryId}")
    public ResponseEntity<ApiResponse<?>> deleteLibrary(@PathVariable Long libraryId) {

        libraryService.deleteLibrary(libraryId);
        return new ResponseEntity<>(new ApiResponse<>("Library is deleted"), HttpStatus.OK);
    }

    @PutMapping(value = "/update/{libraryId}")
    public ResponseEntity<ApiResponse<?>> updateLibrary(@PathVariable Long libraryId, @RequestBody @Valid LibraryDTO libraryDTO) {

        LibraryResponse updateLibrary = libraryService.updateLibraryDetails(libraryId, libraryDTO);
        return new ResponseEntity<>(new ApiResponse<>(updateLibrary), HttpStatus.OK);


    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getLibraryById(@RequestParam("libraryId") Long libraryId) {
        LibraryResponse library = libraryService.findById(libraryId);
        return new ResponseEntity<>(new ApiResponse<>(library), HttpStatus.FOUND);
    }


    @GetMapping(value = "/findAll/{pageNumber}")
    public ResponseEntity<ApiResponse<?>> getAllLibrary(@PathVariable Integer pageNumber) {
        return new ResponseEntity<>(new ApiResponse<>(libraryService.getAllLibraries(pageNumber)), HttpStatus.OK);
    }

}
