package com.jsp.spring.ems.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jsp.spring.ems.utility.ErrorStructure;

@RestControllerAdvice
public class ApplicationHandler {
	@ExceptionHandler
public ResponseEntity<ErrorStructure<String>> handleEmployeeNotFoundById(EmployeeNotFoundByIdException ex) {
	ErrorStructure<String> es=new ErrorStructure<String>();
	es.setErrorcode(HttpStatus.NOT_FOUND.value());
	es.setErrorMessage(ex.getMessage());
	es.setError("Employee object with the requested id is not available in db");
	return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
	
}
	
	public ResponseEntity<ErrorStructure<String>> handleEmployeeDataNotFound(EmployeeDataNotFoundException ex) {
		ErrorStructure<String> es=new ErrorStructure<String>();
		es.setErrorcode(HttpStatus.NOT_FOUND.value());
		es.setErrorMessage(ex.getMessage());
		es.setError("Employee object with the requested data is not available in db");
		return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
		
	}
	public ResponseEntity<ErrorStructure<String>> handleEmployeetitleNotFound(EmployeeNotFoundBytitle et){
		ErrorStructure<String> es=new ErrorStructure<String>();
		es.setErrorcode(HttpStatus.NOT_FOUND.value());
		es.setErrorMessage(et.getMessage());
		es.setError("Employee object with the requested title is not available in db");
		return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
		
	}
	public ResponseEntity<ErrorStructure<String>> handleEmployeeSalaryBetwwenNotFound(EmployessSalaryBetweenNotFound ex){
		ErrorStructure<String> es=new ErrorStructure<String>();
		es.setErrorcode(HttpStatus.NOT_FOUND.value());
		es.setErrorMessage(ex.getMessage());
		es.setError("Employee object with the requested salary between is not available in db");
		return new ResponseEntity<ErrorStructure<String>>(es,HttpStatus.NOT_FOUND);
	}
		
	}

