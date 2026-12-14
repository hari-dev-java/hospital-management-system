package com.bhn.errors;

public class DoctorNotFoundException  extends RuntimeException {
	
	public DoctorNotFoundException(String message) {
		super(message);
	}

}
