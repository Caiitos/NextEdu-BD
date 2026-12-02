package com.example.nextedubd.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> notFound(ResourceNotFoundException e, HttpServletRequest r) {
        return body(HttpStatus.NOT_FOUND, e.getMessage(), r, Map.of());
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiError> conflict(BusinessException e, HttpServletRequest r) {
        return body(HttpStatus.CONFLICT, e.getMessage(), r, Map.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> validation(MethodArgumentNotValidException e, HttpServletRequest r) {
        Map<String, String> d = new LinkedHashMap<>();
        for (FieldError f : e.getBindingResult().getFieldErrors()) d.putIfAbsent(f.getField(), f.getDefaultMessage());
        return body(HttpStatus.BAD_REQUEST, "Verifique os campos enviados.", r, d);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> unreadable(HttpMessageNotReadableException e, HttpServletRequest r) {
        return body(HttpStatus.BAD_REQUEST, "JSON inválido ou valor de enum desconhecido.", r, Map.of());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> integrity(DataIntegrityViolationException e, HttpServletRequest r) {
        return body(HttpStatus.CONFLICT, "A operação viola uma restrição de integridade do banco.", r, Map.of());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> badRequest(IllegalArgumentException e, HttpServletRequest r) {
        return body(HttpStatus.BAD_REQUEST, e.getMessage(), r, Map.of());
    }

    private ResponseEntity<ApiError> body(HttpStatus s, String m, HttpServletRequest r, Map<String, String> d) {
        return ResponseEntity.status(s).body(new ApiError(Instant.now(), s.value(), s.getReasonPhrase(), m, r.getRequestURI(), d));
    }
}
