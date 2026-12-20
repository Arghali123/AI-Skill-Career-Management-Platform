package com.example.backend.dto.response;

public class ApiResponseDTO<T> {

    private boolean success;
    private String message;
    private T data;

    public ApiResponseDTO(
            boolean success,
            String message,
            T data
    )
    {
        this.success=success;
        this.message=message;
        this.data=data;
    }
}
