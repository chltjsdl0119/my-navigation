package com.seungwonnavi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 우리가 의도한 예외나, 런타임 예외를 잡아서 처리
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e) {
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse("ERROR", e.getMessage()));
    }

    record ErrorResponse(String code, String message) {}
}