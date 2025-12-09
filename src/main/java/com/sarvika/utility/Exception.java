package com.sarvika.utility;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.sarvika.exception.ProductException;

@RestControllerAdvice
public class Exception {
	
	private Environment environment;
	
	@ExceptionHandler(MethodArgumentNotValidException.class) 
	public ResponseEntity<ErrorInfo> exceptionHandler(MethodArgumentNotValidException exception){
		
		ErrorInfo errorInfo = new ErrorInfo();
		errorInfo.setErrorCode(HttpStatus.BAD_REQUEST.value());
		errorInfo.setErrorMessage(exception.getBindingResult().getAllErrors().stream().map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining(",")));
		return new ResponseEntity<ErrorInfo>(errorInfo, HttpStatus.BAD_GATEWAY);
	}
	
	@ExceptionHandler(ProductException.class)
	public ResponseEntity<ErrorInfo> exceptionHandler(ProductException ex){
		
		ErrorInfo errorInfo = new ErrorInfo();
		errorInfo.setErrorCode(HttpStatus.NOT_FOUND.value());
		errorInfo.setErrorMessage(environment.getProperty(ex.getMessage()));
		return new ResponseEntity<ErrorInfo>(errorInfo, HttpStatus.NOT_FOUND);
	}
}
