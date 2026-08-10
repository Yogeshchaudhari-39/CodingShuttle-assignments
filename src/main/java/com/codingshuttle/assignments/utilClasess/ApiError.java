package com.codingshuttle.assignments.utilClasess;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ApiError {

    private String message;

    private List<String> subMassages;


}
