package com.ridebooking.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ridebooking.DTO.RideDTO;
import com.ridebooking.DTO.RideResponseDTO;
import com.ridebooking.service.RideService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    // Book a new ride
    @PostMapping("/create")
    public ResponseEntity<RideResponseDTO> bookRide(@RequestBody RideDTO request) {
    	System.out.println("RideController.bookRide():::::::::::::::::::::::::::::::");
        return new ResponseEntity<>(rideService.bookRide(request), HttpStatus.CREATED);
    }

    // Get ride by ID
    @GetMapping("/{id}")
    public ResponseEntity<RideResponseDTO> getRide(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.getRideById(id));
    }

    // Update ride status (ACCEPTED, COMPLETED, CANCELLED)
    @PutMapping("/{id}/status")
    public ResponseEntity<RideResponseDTO> updateRideStatus(@PathVariable Long id,
                                                            @RequestParam String status) {
        return ResponseEntity.ok(rideService.updateRideStatus(id, status));
    }

    // Cancel a ride
    @PutMapping("/{id}/cancel")
    public ResponseEntity<String> cancelRide(@PathVariable Long id) {
        rideService.cancelRide(id);
        return ResponseEntity.ok("Ride cancelled successfully");
    }

    // Get all rides of a rider
    @GetMapping("/rider/{riderId}")
    public ResponseEntity<List<RideResponseDTO>> getRidesByRider(@PathVariable Long riderId) {
        return ResponseEntity.ok(rideService.getRidesByRider(riderId));
    }
}
