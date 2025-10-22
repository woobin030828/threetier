package com.app.threetier.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResonseDTO<T> {
    private String message;
    private T data;

    ApiResonseDTO(String message){
        this.message = message;
    }

    public static <T> ApiResonseDTO<T> of(String message) {
        return new ApiResonseDTO<>(message, null);
    }
    public static <T> ApiResonseDTO<T> of(String message, T data) {
        return new ApiResonseDTO<>(message, data);
    }
}
