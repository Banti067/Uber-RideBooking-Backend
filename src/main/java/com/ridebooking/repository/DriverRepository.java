package com.ridebooking.repository;

import java.sql.Driver;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ridebooking.entity.DriverEntity;

public interface DriverRepository extends JpaRepository<DriverEntity, Long> {

	Optional<DriverEntity> findByPhone(String phone);

	Optional<DriverEntity> findByVehicleNumber(String vehicleNumber);

	boolean existsByPhone(String phone);

	boolean existsByVehicleNumber(String vehicleNumber);

	// Find all available drivers
	List<DriverEntity> findByAvailabilityTrue();
}
