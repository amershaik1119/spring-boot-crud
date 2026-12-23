package com.example.exception;

import java.net.http.HttpResponse.ResponseInfo;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.ExceptionResponseDto;
import com.example.demo.dto.ValidationExceptionResponseDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ExceptionResponseDto> resourceNotFoundExceptionHandler(ResourceNotFoundException ex, HttpServletRequest request){
		
		ExceptionResponseDto responseDto=new ExceptionResponseDto(
				LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(),
				HttpStatus.NOT_FOUND.getReasonPhrase(),
				ex.getMessage(),
				request.getRequestURI()
				);
				
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.body(responseDto);
	}
	
	@ExceptionHandler(DuplicateResourceExceptionHandler.class)
	public ResponseEntity<ExceptionResponseDto> duplicateResourceExceptionHandler(DuplicateResourceExceptionHandler ex, HttpServletRequest request){
		ExceptionResponseDto responseDto=new ExceptionResponseDto(
				LocalDateTime.now(),
				HttpStatus.CONFLICT.value(),
				HttpStatus.CONFLICT.getReasonPhrase(),
				ex.getMessage(),
				request.getRequestURI()
				);
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(responseDto);
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ExceptionResponseDto> runtimeExceptionHandler(RuntimeException ex, HttpServletRequest request){
		ExceptionResponseDto responseDto=new ExceptionResponseDto(
				LocalDateTime.now(),
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
				ex.getMessage(),
				request.getRequestURI()
				);
		
		return ResponseEntity
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(responseDto);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ValidationExceptionResponseDto> methodArgumentNotValidExceptionExceptionHandler(MethodArgumentNotValidException ex, HttpServletRequest request){
		Map<String,String> fieldErrors=new HashMap<>();
		ex.getBindingResult()
		.getFieldErrors()
		.forEach(error->fieldErrors.put(error.getField(),error.getDefaultMessage()));
		
		ValidationExceptionResponseDto responseDto=new ValidationExceptionResponseDto(
				LocalDateTime.now(),
				HttpStatus.BAD_REQUEST.value(),
				HttpStatus.BAD_REQUEST.getReasonPhrase(),
				"Validation Failed",
				request.getRequestURI(),
				fieldErrors
				);
				
		return ResponseEntity
				.status(HttpStatus.BAD_REQUEST)
				.body(responseDto);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ExceptionResponseDto> exceptionHandler(Exception ex, HttpServletRequest request){
		ExceptionResponseDto responseDto=new ExceptionResponseDto(
				LocalDateTime.now(),
				HttpStatus.INTERNAL_SERVER_ERROR.value(),
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
				ex.getMessage(),
				request.getRequestURI()
				);
		return ResponseEntity
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(responseDto);
	}
}
