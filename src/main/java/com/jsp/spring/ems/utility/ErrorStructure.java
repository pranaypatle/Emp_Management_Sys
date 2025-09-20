package com.jsp.spring.ems.utility;

public class ErrorStructure<A> {
	private int errorcode;
	private String errorMessage;
	private A error;
	public int getErrorcode() {
		return errorcode;
	}
	public void setErrorcode(int errorcode) {
		this.errorcode = errorcode;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public A getError() {
		return error;
	}
	public void setError(A error) {
		this.error = error;
	}

}
