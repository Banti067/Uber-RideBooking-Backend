package com.ridebooking.exception.ride;

public class RideAlreadyCompletedException extends RuntimeException {
	public RideAlreadyCompletedException(String message) {
		super(message);
	}
}
