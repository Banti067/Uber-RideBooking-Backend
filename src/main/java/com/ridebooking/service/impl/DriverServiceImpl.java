package com.ridebooking.service.impl;

import org.springframework.stereotype.Service;

import com.ridebooking.DTO.DriverDTO;
import com.ridebooking.DTO.DriverResponseDTO;
import com.ridebooking.entity.DriverEntity;
import com.ridebooking.exception.driver.DriverNotFoundException;
import com.ridebooking.repository.DriverRepository;
import com.ridebooking.service.DriverService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DriverServiceImpl implements DriverService {

	private final DriverRepository driverRepository;

	@Override
	public DriverResponseDTO registerDriver(DriverDTO request) {
		DriverEntity driver = DriverEntity.builder().name(request.getName()).phone(request.getPhone())
				.vehicleNumber(request.getVehicleNumber()).availability(true)
				.currentLocation(request.getCurrentLocation()).build();

		return mapToDTO(driverRepository.save(driver));
	}

	@Override
	public DriverResponseDTO getDriverById(Long id) {
		DriverEntity driver = driverRepository.findById(id)
				.orElseThrow(() -> new DriverNotFoundException("Driver not found: " + id));
		return mapToDTO(driver);
	}

	@Override
	public DriverResponseDTO updateAvailability(Long id, Boolean availability) {
		DriverEntity driver = getDriverEntity(id);
		driver.setAvailability(availability);
		return mapToDTO(driverRepository.save(driver));
	}

	@Override
	public void deleteDriver(Long id) {
		driverRepository.delete(getDriverEntity(id));
	}

	private DriverEntity getDriverEntity(Long id) {
		return driverRepository.findById(id).orElseThrow(() -> new DriverNotFoundException("Driver not found: " + id));
	}

	private DriverResponseDTO mapToDTO(DriverEntity driver) {
		return DriverResponseDTO.builder().id(driver.getId()).name(driver.getName()).phone(driver.getPhone())
				.vehicleNumber(driver.getVehicleNumber()).availability(driver.getAvailability())
				.currentLocation(driver.getCurrentLocation()).build();
	}
}
