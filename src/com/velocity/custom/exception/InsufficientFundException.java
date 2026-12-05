package com.velocity.custom.exception;

public class InsufficientFundException extends RuntimeException {

	public InsufficientFundException(String message) {
		//message contain Insufficient Fund in your account
		super(message);
	}
}
