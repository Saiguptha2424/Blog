package com.Backend.Blog.exceptions;

import com.Backend.Blog.payloads.common.ErrorData;
import com.Backend.Blog.payloads.common.UserServiceReturnValue;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<UserServiceReturnValue> handleResourceNotFoundException(ResourceNotFoundException exe){
        UserServiceReturnValue value=UserServiceReturnValue.builder()
                .status("Failed")
                .errorCode("ER-001")
                .errorData(ErrorData.builder()
                        .message(exe.getMessage())
                        .build())
                .data(null)
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(value);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<UserServiceReturnValue> handleMethodArgumentNotValidException(MethodArgumentNotValidException exe){
        UserServiceReturnValue value=UserServiceReturnValue.builder()
                .status("Failed")
                .errorCode("ER_002")
                .errorData(ErrorData.builder()
                        .message(exe.getBindingResult().getFieldErrors().stream()
                                .map(error->error.getField()+": "+error.getDefaultMessage())
                                .collect(Collectors.joining(", ")))
                        .build())
                .data(null)
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(value);
    }
}
