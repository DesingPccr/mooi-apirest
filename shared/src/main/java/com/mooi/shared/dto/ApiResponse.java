package com.mooi.shared.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private String path;
    private int status;
    private LocalDateTime timestamp;

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(boolean success, String message, T data, String path, int status) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.path = path;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this.data= data;
        this.success = true;
        this.message = "Success";
        this.timestamp = LocalDateTime.now();
    }
}