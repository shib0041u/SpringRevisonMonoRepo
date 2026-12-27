package com.job.A1_MapStruct.customExceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.job.A1_MapStruct.dto.ErrorResponseDTO;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(ResourceNotAvailable.class)
	public ResponseEntity<ErrorResponseDTO> handleResourceNotAvailable(
			ResourceNotAvailable exception, HttpServletRequest request){
		
		ErrorResponseDTO error = new ErrorResponseDTO(
	            LocalDateTime.now(),
	            HttpStatus.NOT_FOUND.value(),
	            HttpStatus.NOT_FOUND.getReasonPhrase(),
	            exception.getMessage(),
	            request.getRequestURI(),
	            null		// validation error N/A
	        );
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDTO> handleUnexpectedException(
			Exception exception, HttpServletRequest request){
		 	ErrorResponseDTO error = new ErrorResponseDTO(
		            LocalDateTime.now(),
		            HttpStatus.INTERNAL_SERVER_ERROR.value(),
		            HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
		            "An unexpected error occurred. Please try again later.",
		            request.getRequestURI(),
		            null		// N/A
		        );
		        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}
