package com.ridebooking.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.ridebooking.exception.common.InvalidRequestException;
import com.ridebooking.exception.common.ResourceAlreadyExistsException;
import com.ridebooking.exception.driver.DriverNotAvailableException;
import com.ridebooking.exception.driver.DriverNotFoundException;
import com.ridebooking.exception.ride.InvalidRideStatusException;
import com.ridebooking.exception.ride.RideAlreadyCompletedException;
import com.ridebooking.exception.ride.RideNotFoundException;
import com.ridebooking.exception.rider.RiderAlreadyExistsException;
import com.ridebooking.exception.rider.RiderNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private ErrorResponse build(HttpStatus status, String message, WebRequest request) {
		return ErrorResponse.builder().timestamp(LocalDateTime.now()).status(status.value())
				.error(status.getReasonPhrase()).message(message)
				.path(request.getDescription(false).replace("uri=", "")).build();
	}

	// Rider Exceptions
	@ExceptionHandler(RiderNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleRiderNotFound(RiderNotFoundException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.NOT_FOUND, ex.getMessage(), request), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(RiderAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleRiderExists(RiderAlreadyExistsException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.CONFLICT, ex.getMessage(), request), HttpStatus.CONFLICT);
	}

	// Driver Exceptions
	@ExceptionHandler(DriverNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleDriverNotFound(DriverNotFoundException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.NOT_FOUND, ex.getMessage(), request), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(DriverNotAvailableException.class)
	public ResponseEntity<ErrorResponse> handleDriverUnavailable(DriverNotAvailableException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.BAD_REQUEST, ex.getMessage(), request), HttpStatus.BAD_REQUEST);
	}

	// Ride Exceptions
	@ExceptionHandler(RideNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleRideNotFound(RideNotFoundException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.NOT_FOUND, ex.getMessage(), request), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InvalidRideStatusException.class)
	public ResponseEntity<ErrorResponse> handleInvalidStatus(InvalidRideStatusException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.BAD_REQUEST, ex.getMessage(), request), HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(RideAlreadyCompletedException.class)
	public ResponseEntity<ErrorResponse> handleCompletedRide(RideAlreadyCompletedException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.CONFLICT, ex.getMessage(), request), HttpStatus.CONFLICT);
	}

	// Common Exceptions
	@ExceptionHandler(InvalidRequestException.class)
	public ResponseEntity<ErrorResponse> handleInvalidRequest(InvalidRequestException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.BAD_REQUEST, ex.getMessage(), request), HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(ResourceAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleResourceExists(ResourceAlreadyExistsException ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.CONFLICT, ex.getMessage(), request), HttpStatus.CONFLICT);
	}

	// Fallback
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneral(Exception ex, WebRequest request) {
		return new ResponseEntity<>(build(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), request),
				HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
