package com.jsp.empmanagement.exception;

import com.jsp.empmanagement.util.ResponseStructure;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
//    @ExceptionHandler(EmployeeNotFound.class)
//    public ResponseEntity<String> handleEmployeeNotFound(EmployeeNotFound e){
//        e.printStackTrace();
//        return new ResponseEntity<String>(e.getMessage(), HttpStatus.NOT_FOUND);
//    }

    @ExceptionHandler(EmployeeNotFound.class)
    public ResponseEntity<ResponseStructure<String>> handleEmployeeNotFound(EmployeeNotFound e){
        log.error("No User Found");
        e.printStackTrace();
        ResponseStructure responseStructure = new ResponseStructure();
        responseStructure.setDateTime(LocalDateTime.now());
        responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
        responseStructure.setMessage("Exception Occurred");
        responseStructure.setData(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseStructure);
    }

    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<ResponseStructure<String>> handleInvalidPasswordException(InvalidPasswordException e){
        log.error("Error: Invalid Password");
        ResponseStructure responseStructure = new ResponseStructure();
        responseStructure.setDateTime(LocalDateTime.now());
        responseStructure.setStatusCode(HttpStatus.UNAUTHORIZED.value());
        responseStructure.setMessage("Exception Occurred");
        responseStructure.setData(e.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(responseStructure);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseStructure<Map<String, String>>>
    handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        ResponseStructure<Map<String, String>> responseStructure = new ResponseStructure<>();
        responseStructure.setDateTime(LocalDateTime.now());
        responseStructure.setStatusCode(HttpStatus.BAD_REQUEST.value());
        responseStructure.setMessage("Validation Error");
        responseStructure.setData(errors);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(responseStructure);
    }


}
