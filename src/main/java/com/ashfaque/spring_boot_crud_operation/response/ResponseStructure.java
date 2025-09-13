package com.ashfaque.spring_boot_crud_operation.response;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
@SuppressWarnings(value = "unused")
public class ResponseStructure<T> {
    private int statusCode;
    private String description;
    private String message;
    private T data;
}
