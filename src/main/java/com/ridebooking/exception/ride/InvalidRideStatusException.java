package com.ridebooking.exception.ride;

public class InvalidRideStatusException extends RuntimeException {
	public InvalidRideStatusException(String message) {
		super(message);
	}
}
