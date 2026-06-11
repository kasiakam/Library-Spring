package com.example.demo.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String,Object> notFound(ResourceNotFoundException ex){
		Map<String,Object>
		error=new LinkedHashMap<>();
		
		error.put("timestamp",LocalDateTime.now());
		error.put("status", 404);
		error.put("error", "Not Found");
		error.put("message", ex.getMessage());
		
		return error;
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String,Object> badRequest(IllegalArgumentException ex){
		Map<String,Object> error=new LinkedHashMap<>();
		
		error.put("timestamp",LocalDateTime.now());
		error.put("status", 400);
		error.put("error", "Bad Request");
		error.put("message", ex.getMessage());
		
		return error;
		
	}
	
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public Map<String,Object> internalServerError(Exception ex){
		Map<String,Object> error=new LinkedHashMap<>();
		
		error.put("timestamp", LocalDateTime.now());
		error.put("status", 500);
		error.put("error", "Inetrnal Server Error");
		error.put("message", "Wystąpił nieoczekiwany błąd serwera");
		
		return error;
	}
}
