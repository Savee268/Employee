package com.Employee.GlobalExceptionHandler;

public class AgeNotFoundException extends Exception {
	public AgeNotFoundException(String num) {
		super(num);
	}
}
