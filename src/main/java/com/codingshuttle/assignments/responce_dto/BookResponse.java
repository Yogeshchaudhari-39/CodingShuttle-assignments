package com.codingshuttle.assignments.responce_dto;

import java.time.LocalDate;

public record BookResponse(
        Integer id,
        String title,
        String author,
        String libraryName,
        Double price,
        LocalDate createdAt
) { }
