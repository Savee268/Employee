package com.Employee.GlobalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

@RestController 

public class SalaryGlobalException {

		@ExceptionHandler(SalaryNotFoundException.class)
		public ResponseEntity<Object>root(SalaryNotFoundException e){
			return new ResponseEntity<Object>(e.getMessage(),HttpStatus.ALREADY_REPORTED);
		}
		}

