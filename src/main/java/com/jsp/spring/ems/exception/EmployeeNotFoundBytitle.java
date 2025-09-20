package com.jsp.spring.ems.exception;

public class EmployeeNotFoundBytitle extends RuntimeException {
private String message;

public String getMessage() {
	return message;
}

public EmployeeNotFoundBytitle(String message) {
	super();
	this.message = message;
}

}
