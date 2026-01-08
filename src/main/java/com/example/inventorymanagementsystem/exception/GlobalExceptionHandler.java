package com.example.inventorymanagementsystem.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<Map<String,Object>> notavailable(ProductNotFoundException ex){
		
		Map<String,Object> error = new LinkedHashMap<>();
		error.put("timestamp", LocalDateTime.now());
		error.put("status",404);
		error.put("error","Not Found");
		error.put("Message",ex.getMessage());
		
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> notValid(MethodArgumentNotValidException ex){
		
		Map<String,String> error = new LinkedHashMap<>();
		List<FieldError> fielderror = ex.getBindingResult().getFieldErrors();
		
		for(FieldError e : fielderror) {
			error.put(e.getField(), e.getDefaultMessage());
		}
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<Map<String, Object>> handleTypeMismatch(
	        MethodArgumentTypeMismatchException ex) {

	    Map<String, Object> error = new LinkedHashMap<>();
	    error.put("timestamp", LocalDateTime.now());
	    error.put("status", 400);
	    error.put("error", "Bad Request");
	    error.put("message", "Invalid product ID format. Please provide a valid UUID.");

	    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}

	
}
