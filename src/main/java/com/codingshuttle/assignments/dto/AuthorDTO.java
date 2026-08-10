package com.codingshuttle.assignments.dto;

import com.codingshuttle.assignments.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record AuthorDTO(

        @NotBlank(message = "Author name cannot be blank or null")
        @Size(min = 5,max = 50,message = "Author name between min 5 and max 50 characters")
        String name,

        List<Book> books



) {
}
