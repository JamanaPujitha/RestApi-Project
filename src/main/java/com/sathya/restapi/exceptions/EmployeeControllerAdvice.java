package com.sathya.restapi.exceptions;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.swagger.v3.oas.annotations.headers.Header;

import org.springframework.web.bind.MethodArgumentNotValidException;

@RestControllerAdvice
public class EmployeeControllerAdvice {

    @ExceptionHandler(EmployeNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(EmployeNotFoundException ex) {
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
        apiErrorResponse.setMessage(ex.getMessage());
        apiErrorResponse.setTimestamp(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                             .header("Error info", "Employee with id does not exist")
                             .body(apiErrorResponse);
    }
   
    
    
    @ExceptionHandler(IlligalDepartmentArgumentException.class)

    public ResponseEntity<ApiErrorResponse> handleDeptNotFound(IlligalDepartmentArgumentException id) {
        ApiErrorResponse apiErrorResponse = new ApiErrorResponse();
        apiErrorResponse.setStatuscode(HttpStatus.BAD_REQUEST.value());
        apiErrorResponse.setMessage(id.getMessage());
        apiErrorResponse.setTimestamp(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .header("Error info", "Department is Invalid please check the department ")
                             .body(apiErrorResponse);
    }
    
   

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        
        ex.getBindingResult()
          .getFieldErrors()
          .forEach(error -> {
              String fieldName = error.getField();
              String message = error.getDefaultMessage();
              errors.put(fieldName, message);
          });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                             .header("Error Info", "Validations are not valid")
                             .body(errors);
    }

}

