package com.codingshuttle.assignments.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LibraryDTO(



        @NotBlank(message = "Library Name Cannot be blank Or Null")
        @Size(min = 5, max = 100, message = "library name should in between min 5 and max 100 characters")
        String libraryName,

        @NotBlank(message = "Library Name Cannot be blank Or Null")
        @Size(min = 5, max = 100, message = "library name should in between min 5 and max 100 characters")
        String location
) {

}
