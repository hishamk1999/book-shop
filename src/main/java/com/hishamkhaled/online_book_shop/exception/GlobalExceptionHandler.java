package com.hishamkhaled.online_book_shop.exception;

import com.hishamkhaled.online_book_shop.common.response.ApiError;
import com.hishamkhaled.online_book_shop.common.response.ApiResponse;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Resource Not Found
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFound(EntityNotFoundException ex) {
        ApiResponse<Void> response = ApiResponse.failure(
                "Resource not found",
                List.of(new ApiError("id", ex.getMessage()))
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    // Validation Errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex) {
        List<ApiError> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> new ApiError(error.getField(), error.getDefaultMessage()))
                .toList();

        ApiResponse<Void> response = ApiResponse.failure("Validation failed", errors);

        return ResponseEntity.badRequest().body(response);
    }
}
