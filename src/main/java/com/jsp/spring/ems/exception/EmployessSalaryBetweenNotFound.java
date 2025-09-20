package com.jsp.spring.ems.exception;

public class EmployessSalaryBetweenNotFound extends RuntimeException {
private String message;

public String getMessage() {
	return message;
}

public EmployessSalaryBetweenNotFound(String message) {
	super();
	this.message = message;
}


}
