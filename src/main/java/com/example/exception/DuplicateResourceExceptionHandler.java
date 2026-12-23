package com.example.exception;

public class DuplicateResourceExceptionHandler extends RuntimeException{
	public DuplicateResourceExceptionHandler(String message) {
		super(message);
	}

}
