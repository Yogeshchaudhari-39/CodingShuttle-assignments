package com.codingshuttle.assignments.projections;

import java.time.LocalDate;

public interface BookProjection {

    Long getId();

    String getTitle();

    Double getPrice();

    LocalDate getCreatedAt();

    String getAuthorName();

}
