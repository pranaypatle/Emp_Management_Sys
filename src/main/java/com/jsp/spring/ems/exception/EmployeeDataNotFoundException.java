package com.jsp.spring.ems.exception;

public class EmployeeDataNotFoundException extends RuntimeException {
 private String message;

public EmployeeDataNotFoundException(String message) {
	super();
	this.message = message;
}

public String getMessage() {
	return message;
}


}
