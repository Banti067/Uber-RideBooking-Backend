package com.ridebooking.exception.ride;

public class RideNotFoundException extends RuntimeException {
	public RideNotFoundException(String message) {
		super(message);
	}
}
