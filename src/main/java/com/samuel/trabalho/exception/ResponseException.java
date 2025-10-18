package com.samuel.trabalho.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

public class ResponseException extends RuntimeException {
    @Getter private HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
    public ResponseException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
