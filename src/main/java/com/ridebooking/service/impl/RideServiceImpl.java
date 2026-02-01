package com.ridebooking.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ridebooking.DTO.RideDTO;
import com.ridebooking.DTO.RideResponseDTO;
import com.ridebooking.entity.DriverEntity;
import com.ridebooking.entity.RideEntity;
import com.ridebooking.entity.RiderEntity;
import com.ridebooking.exception.driver.DriverNotAvailableException;
import com.ridebooking.exception.ride.RideNotFoundException;
import com.ridebooking.exception.rider.RiderNotFoundException;
import com.ridebooking.repository.DriverRepository;
import com.ridebooking.repository.RideRepository;
import com.ridebooking.repository.RiderRepository;
import com.ridebooking.service.RideService;
import com.ridebooking.util.RideStatus;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class RideServiceImpl implements RideService {

	private final RideRepository rideRepository;
	private final RiderRepository riderRepository;
	private final DriverRepository driverRepository;

	@Override
	public RideResponseDTO bookRide(RideDTO request) {

		RiderEntity rider = riderRepository.findById(request.getRiderId())
				.orElseThrow(() -> new RiderNotFoundException("Rider not found"));

		List<DriverEntity> drivers = driverRepository.findByAvailabilityTrue();

		if (drivers.isEmpty()) {
			throw new DriverNotAvailableException("No drivers available");
		}

		DriverEntity driver = drivers.get(0);

		// Lock driver
		driver.setAvailability(false);
		driverRepository.save(driver);

		RideEntity ride = RideEntity.builder().rider(rider).driver(driver).source(request.getSource())
				.destination(request.getDestination()).fare(request.getFare()).status(request.getStatus()).build();

		return mapToDTO(rideRepository.save(ride));
	}

	@Override
	public RideResponseDTO getRideById(Long rideId) {
		return mapToDTO(getRide(rideId));
	}

	@Override
	public RideResponseDTO updateRideStatus(Long rideId, String status) {

		RideEntity ride = getRide(rideId);

		RideStatus newStatus = RideStatus.valueOf(status.toUpperCase());

		ride.setStatus(newStatus);

		// Release driver if ride finished or cancelled
		if (newStatus == RideStatus.CANCELLED || newStatus == RideStatus.COMPLETED) {
			DriverEntity driver = ride.getDriver();
			driver.setAvailability(true);
			driverRepository.save(driver);
		}

		return mapToDTO(rideRepository.save(ride));
	}

	@Override
	public RideResponseDTO cancelRide(Long rideId) {

		RideEntity ride = getRide(rideId);

		if (ride.getStatus() == RideStatus.COMPLETED) {
			throw new RuntimeException("Completed ride cannot be cancelled");
		}

		ride.setStatus(RideStatus.CANCELLED);

		DriverEntity driver = ride.getDriver();
		driver.setAvailability(true);

		driverRepository.save(driver);
		rideRepository.save(ride);

		return mapToDTO(ride);
	}

	@Override
	public List<RideResponseDTO> getRidesByRider(Long riderId) {

		return rideRepository.findByRiderId(riderId).stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	private RideEntity getRide(Long id) {
		return rideRepository.findById(id).orElseThrow(() -> new RideNotFoundException("Ride not found"));
	}

	private RideResponseDTO mapToDTO(RideEntity ride) {

		return RideResponseDTO.builder().rideId(ride.getId()).riderId(ride.getRider().getId())
				.driverId(ride.getDriver().getId()).source(ride.getSource()).destination(ride.getDestination())
				.fare(ride.getFare()).status(ride.getStatus()).build();
	}
}
