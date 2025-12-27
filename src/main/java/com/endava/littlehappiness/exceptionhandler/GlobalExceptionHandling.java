package com.endava.littlehappiness.exceptionhandler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.endava.littlehappiness.models.GlobalExceptionResponse;

@RestControllerAdvice
public class GlobalExceptionHandling extends ResponseEntityExceptionHandler {
	@ExceptionHandler(exception = Exception.class)
	public final ResponseEntity<GlobalExceptionResponse> handleAllExceptions(Exception ex, WebRequest request) {

		GlobalExceptionResponse response = new GlobalExceptionResponse(LocalDateTime.now(), ex.getMessage(),
				HttpStatus.BAD_REQUEST.value());
		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
}
