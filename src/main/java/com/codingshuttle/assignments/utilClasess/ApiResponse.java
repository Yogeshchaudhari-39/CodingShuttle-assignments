package com.codingshuttle.assignments.utilClasess;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiResponse<T> {

    private T data;
    private ApiError error;
    private LocalDateTime timestamp;


    public ApiResponse(T data) {
        this.timestamp=LocalDateTime.now();
        this.data = data;
    }

    public ApiResponse(ApiError error) {
        this.timestamp=LocalDateTime.now();
        this.error = error;
    }
}
