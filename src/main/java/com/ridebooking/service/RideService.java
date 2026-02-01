package com.ridebooking.service;

import java.util.List;

import com.ridebooking.DTO.RideDTO;
import com.ridebooking.DTO.RideResponseDTO;

public interface RideService {

	RideResponseDTO bookRide(RideDTO request);

    RideResponseDTO getRideById(Long rideId);

    RideResponseDTO updateRideStatus(Long rideId, String status);

    RideResponseDTO cancelRide(Long rideId);

    List<RideResponseDTO> getRidesByRider(Long riderId);
}
