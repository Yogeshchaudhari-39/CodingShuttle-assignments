package com.codingshuttle.assignments.dto;

import com.codingshuttle.assignments.entity.Author;
import com.codingshuttle.assignments.entity.Library;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record BookDTO(

        @NotBlank(message = "Book name cannot be blank")
        @Size(min = 2, max = 50, message = "Book title length should be min 2 characters and max 50 characters")
        String title,


        Author author,


        Library library,

        @DecimalMax(value = "10000")
        @DecimalMin(value = "150")
        Double price


) {
}
