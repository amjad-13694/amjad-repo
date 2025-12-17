package com.example.demo.Exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptions {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>>handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){

		Map<String, String>eMap = new HashMap<String, String>();
		
		ex.getBindingResult().getFieldErrors().forEach(error->{
			eMap.put(error.getField(),error.getDefaultMessage());
		});
		
		Map<String, Object> expMap = new HashMap<String, Object>();
		
		expMap.put("Status", "Failed");
		expMap.put("eeror", eMap);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(expMap);
	}
	
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>>handleAllExceptions(Exception e)
	{
		Map<String, Object> emap = new HashMap<String, Object>();
		
		emap.put("status", "Failed");
		emap.put("message", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(emap);
		
		
	}
}
