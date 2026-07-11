package com.example.payflowengine.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({ResourceNotFoundException.class})
    public ResponseEntity<Object>handleResourceNotFound(ResourceNotFoundException ex){
        Map<String,Object> body=new HashMap<>();
        body.put("timestamp",LocalDateTime.now());
        body.put("message",ex.getMessage());
        body.put("status",HttpStatus.NOT_FOUND.value());
        body.put("error","Resource Not found");
        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);


    }
    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<Object> handleInsuficientBalance(InsufficientBalanceException ex){
        Map<String,Object> body =new HashMap<>();
        body.put("timestamp",LocalDateTime.now());
        body.put("message",ex.getMessage());
        body.put("status",HttpStatus.BAD_REQUEST.value());
        body.put("error","Insufficient Balance");

          return new ResponseEntity<>(body,HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(DublicateTransactionException.class)
    public ResponseEntity<Object> handleDublicateTransaction(DublicateTransactionException ex){
        Map<String,Object> body=new HashMap<>();
        body.put("timestamp",LocalDateTime.now());
        body.put("message",ex.getMessage());
        body.put("status",HttpStatus.CONFLICT.value());
        body.put("error","DublicateTransactionException");
        return new ResponseEntity<>(body,HttpStatus.CONFLICT);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException ex){
        Map<String,Object> body=new HashMap<>();
        body.put("timestamp",LocalDateTime.now());
        body.put("status",HttpStatus.BAD_REQUEST.value());
        Map<String,String> errors=new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error->
                errors.put(error.getField(),error.getDefaultMessage())
        );
        body.put("errors",errors);
        return new ResponseEntity<>(body,HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Object> handleRuntimeException(RuntimeException ex){
        Map<String,Object> body=new HashMap<>();
        body.put("timestamp",LocalDateTime.now());
        body.put("message",ex.getMessage());
        body.put("status",HttpStatus.BAD_REQUEST.value());
        body.put("error","Bad Request");
        return new ResponseEntity<>(body,HttpStatus.BAD_REQUEST);
    }

}
